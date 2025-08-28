package com.segurosbolivar.polizas.services.impl;

import com.bolivar.error.handling.constants.TipoErrorEnum;
import com.bolivar.error.handling.exception.BolivarBusinessException;
import com.bolivar.error.handling.model.ExceptionDetailModel;
import com.google.gson.Gson;
import com.segurosbolivar.config.ErrorsCodeEnum;
import com.segurosbolivar.polizas.domain.dto.PolicyDTO;
import com.segurosbolivar.polizas.domain.dto.SimonDebtDTO;
import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ErrorDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.domain.dto.model.*;
import com.segurosbolivar.polizas.repository.BcProductRepository;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * <br>PolizaWorldServiceImpl.<br/>
 *
 * @author DREAMCODE
 * @since 27/05/2021
 * @version 1.0 Historia de Modificaciones --------------------------- Autor
 * Fecha Modificacion DREAMCODE 27/05/2021 Creaci\u00f3n DREAMCODE 11/05/2021
 * Gesti\u00f3n de errores ----------------- --------------
 * ----------------------------
 */
@Service
public class PolizaWorldServiceImpl implements PolizaWorldService {

    private static final String MIME_TYPE = "application/json";
    @Value("${polizasServiceUrl}")
    private String endPointPolizas;
    @Value("${polizasFutureServiceUrl}")
    private String endPointPolizasFuture;
    @Value("${polizasTransversalv3}")
    private String endPointPolizasv3;
    @Value("${vehiculoServiceUrl}")
    private String endPointPlates;
    @Value("${polizasServiceUrlApiKey}")
    private String endPointPolizasApiKey;
    @Value("${parameterXop}")
    private String paramXOP;
    @Value("${vehiculoServiceUrlApiKey}")
    private String endPointPlatesApiKey;
    @Value("${vehiculoServicePath}")
    private String pathPlate;
    @Value("${polizasServicesPath}")
    private String pathPolicy;
    @Value("${polizasTransversal}")
    private String endPointPolizasTransversal;

    private static final String MOBILITY_WORLD = "VEHICULOS";
    private static final String SALUD_VIDA_WORLD = "SALUD-VIDA";
    private static final String SALUD_WORLD = "SALUD";
    private static final String SUBMUNDO = "nombreSubMundo";
    private static final String MOBILITY_KEY = "nombreMundo";
    private static final String MOBILITY_SUB_WORLD = "subMundos";
    private static final String MOBILITY_RIESGO_KEY = "riesgos";
    private static final String MOBILITY_POLIZA_KEY = "polizas";
    private static final String MOBILITY_PLATE_KEY = "identificacionRiesgo";
    private static final String MOBILITY_SUBPRODUCT_CODE_KEY = "codSubProducto";
    private static final String MOBILITY_CODSECC_KEY = "codSecc";
    private static final String API_KEY = "x-api-key";
    private static final String X_OP = "x-op";
    private static final String PLATE_KEY = "placa";
    private static final String CONDITION_ERROR = "{#result != null && #result.isHasErrors()}";
    private static final String CONDITION_NULL = "#result == null";
    private static final String ERROR_N01 = "El servicio consumido generarpolizaspdf del repositorio comunes-poliza-ms retornó error";
    private static final String USUARIO = "&usuario=";
    private static final String TIPO_POLIZA = "&tipoPoliza=";
    private static final String SECU_POLIZA = "&secuPoliza=";
    private static final String SECCION = "&seccion=";
    private static final String RIESGO = "&riesgo=";
    private static final String RAMO = "&ramo=";
    private static final String NUMERO_POLIZA = "&numeroPoliza=";
    private static final String ENDOSO = "&endoso=";
    private static final String COMPANIA = "compania=";
    private static final String POLIZAS_PDF = "polizas/Pdf?";
    private static final String DEBT_SIMON = "deuda_simon";
    private static final Logger LOG = LogManager.getLogger(PolizaWorldServiceImpl.class);

    private final BcProductRepository bcProductRepository;

    @Autowired
    public PolizaWorldServiceImpl(BcProductRepository bcProductRepository) {
        this.bcProductRepository = bcProductRepository;
    }

    @Override
    @Cacheable(value = ":polizas:getPolizasWorld", cacheManager = "getCachePolizas", key = "{#documentType,#document}", unless = CONDITION_ERROR)
    public ResponseDTO getPolizasBolivarWorlds(String documentType, String document) {
        Boolean validateFuture = false;
        LOG.info("Entró a la implementación del servicio consultar polizas");
        LOG.info("Url del servicio sin parámetros: {}", endPointPolizas);
        String finalUri = endPointPolizas.concat(pathPolicy).concat("?tipoDocumento=".concat(documentType).concat("&numeroDocumento=".concat(document)));
        LOG.info("Url del servicio con parámetros: {}", finalUri);
        PolicyDTO policyDTO = new PolicyDTO();
        try {
            LOG.info("Inicia llamado al servicio de consultar pólizas");
            var response = getWebClient().get().
                    uri(finalUri).
                    header(API_KEY, endPointPolizasApiKey).
                    retrieve().bodyToMono(ArrayList.class).block();

            policyDTO = this.validateService(response, validateFuture, document);
            return new ResponseBuilderCommonsAPI(policyDTO).getResponseDTO();
        } catch (org.springframework.web.reactive.function.client.WebClientResponseException err) {
            policyDTO = this.badRequest(err);
            return new ResponseBuilderCommonsAPI(policyDTO).getResponseDTO();
        } catch (Exception err) {
            policyDTO = this.internalServerError(err);
            return new ResponseBuilderCommonsAPI(policyDTO).getResponseDTO();
        }
    }

    @Override
    @Cacheable(value = ":polizas:getPolizasFuturas", cacheManager = "getCachePolizasFuture", key = "{#documentType,#document, #dateConsult}", unless = CONDITION_ERROR)
    public ResponseDTO getPolizasFuture(String documentType, String document, String dateConsult) {
        LOG.info("Entró a la implementación del servicio consultar polizas futuras");
        return executePolizasService(documentType, document, dateConsult, endPointPolizasFuture, "pólizas futuras", false);
    }

    @Override
    @Cacheable(value = ":polizas:getPolizasClienteV3", cacheManager = "getCachePolizasFuture", key = "{#documentType,#document, #dateConsult}", unless = CONDITION_ERROR)
    public ResponseDTO getPolizasClienteV3(String documentType, String document, String dateConsult) {
        LOG.info("Entró a la implementación del servicio consultar polizas cliente V3");
        return executePolizasService(documentType, document, dateConsult, endPointPolizasv3, "pólizas Cliente V3", true);
    }

    private PolicyDTO validateService(ArrayList response, Boolean validateFuture, String document) {
        PolicyDTO policyDTO = new PolicyDTO();
        LOG.info("Respuesta del servicio de consultar polizas V3: {}", (new Gson().toJson(response)));
        if (response != null) {
            LOG.info("Inicia proceso de validar respuesta");

            List<BcProductEntity> lstProductsAndSubProducts = listaBcProducts();
            LOG.info("Lista productos y subproductos configurados: {}", (new Gson().toJson(lstProductsAndSubProducts)));
            if (validateFuture) {
                List<LinkedHashMap> filteredResponse = new ArrayList<>();

                response.forEach(map -> {
                    var world = (LinkedHashMap) map;

                    this.validateResponse(lstProductsAndSubProducts, world, validateFuture);

                    if (world != null && !world.isEmpty()) {
                        filteredResponse.add(world);
                    } else {
                        world = new LinkedHashMap<>();
                        filteredResponse.add(world);
                    }
                });

                LOG.info("Respuesta validada: {}", filteredResponse);
                policyDTO.setPolicys(filteredResponse);
            } else {
                response.forEach(map
                        -> {
                    var world = (LinkedHashMap) map;
                    if (world.get(MOBILITY_KEY) != null && world.get(MOBILITY_KEY).equals(MOBILITY_WORLD)) {
                        LOG.info("Encontro poliza de movilidad");
                        this.validateResponse(lstProductsAndSubProducts, world, validateFuture);
                    }

                    if (world.get(MOBILITY_KEY) != null && world.get(MOBILITY_KEY).equals(SALUD_VIDA_WORLD)) {
                        LOG.info("Encontro poliza de movilidad");
                        this.setAseguradoSalud(world, document);
                    }
                });
                LOG.info("Respuesta validada: {}", String.valueOf(response));
                policyDTO.setPolicys(response);
            }
        }
        return policyDTO;
    }

    public void validateResponse(List<BcProductEntity> lstProductsAndSubProducts, LinkedHashMap<String, Object> world, Boolean validateFuture) {

        ArrayList<LinkedHashMap<String, Object>> mobileSubWorld = (ArrayList<LinkedHashMap<String, Object>>) world.get(MOBILITY_SUB_WORLD);
        mobileSubWorld.forEach(mobilityWorld -> {

            ArrayList<LinkedHashMap<String, Object>> riesgos = (ArrayList<LinkedHashMap<String, Object>>) mobilityWorld.get(MOBILITY_RIESGO_KEY);
            riesgos.forEach(riesgoMap -> {

                var infoPlate = getInfoPlate(String.valueOf(riesgoMap.get(MOBILITY_PLATE_KEY)));
                if (infoPlate != null) {
                    riesgoMap.putAll(infoPlate);
                    LOG.info("Parámetros de riesgo: {}", riesgoMap);
                }

                LOG.info("Inicia proceso para validar adición de parámetros de productos y subproductos");
                ArrayList<LinkedHashMap<String, Object>> polizas = (ArrayList<LinkedHashMap<String, Object>>) riesgoMap.get(MOBILITY_POLIZA_KEY);

                Iterator<LinkedHashMap<String, Object>> iterator = polizas.iterator();
                while (iterator.hasNext()) {
                    LinkedHashMap<String, Object> polizaMap = iterator.next();
                    String subProductCode = String.valueOf(polizaMap.get(MOBILITY_SUBPRODUCT_CODE_KEY));
                    String codSecc = String.valueOf(polizaMap.get(MOBILITY_CODSECC_KEY));

                    this.validateProductsAndSubProducts(lstProductsAndSubProducts, codSecc, subProductCode, polizaMap, validateFuture);
                    LOG.info("Parámetros de póliza: {}", polizaMap);

                    if (polizaMap == null || polizaMap.isEmpty()) {
                        iterator.remove();
                    }
                }

                if (polizas.isEmpty()) {
                    LOG.info("No quedan pólizas, se eliminará el submundo de movilidad");
                    mobilityWorld.put(MOBILITY_RIESGO_KEY, null);
                }
            });
        });

        boolean isEmptyWorld = mobileSubWorld.stream().allMatch(mw -> mw.get(MOBILITY_RIESGO_KEY) == null);
        if (isEmptyWorld) {
            LOG.info("No quedan elementos en `mobileSubWorld`, se eliminará el mundo");
            world.clear();
        }
    }

    private List<BcProductEntity> listaBcProducts() {
        return bcProductRepository.findAll();
    }

    public void validateProductsAndSubProducts(List<BcProductEntity> lstProductsAndSubProducts, String codSecc, String subProductCode, LinkedHashMap polizaMap, Boolean validateFuture) {
        LOG.info("Entró a validar productos y subproductos de la póliza");

        BcProductEntity bcProductEntity;
        if (!subProductCode.equals("null")) {
            bcProductEntity = lstProductsAndSubProducts.stream()
                    .filter(product -> product.getSubProductCode() != null && product.getSubProductCode().equals(subProductCode))
                    .findAny()
                    .orElse(null);
        } else {
            bcProductEntity = lstProductsAndSubProducts.stream()
                    .filter(product -> product.getCodSecc() != null && product.getCodSecc().equals(codSecc))
                    .findAny()
                    .orElse(null);
        }

        if (bcProductEntity == null || !bcProductEntity.isFutureValidity()) {
            LOG.info("Producto o subproducto no tiene validez futura, eliminando del polizaMap.");
            polizaMap.clear();
            return;
        }

        LinkedHashMap<String, Boolean> subProductInfo = null;
        if (bcProductEntity != null) {
            LOG.info("Crea lista con información de prod y subprod configurada y se adiciona a la respuesta del servicio de póliza");
            subProductInfo = new LinkedHashMap<>();
            subProductInfo.put("mcaOfiVirtualProd", bcProductEntity.isMcaOfiVirtualProd());
            subProductInfo.put("mcaOfiVirtualSubProd", bcProductEntity.isMcaOfiVirtualSubProd());
            subProductInfo.put("carousel", bcProductEntity.isCarousel());
            subProductInfo.put("myInsurance", bcProductEntity.isMyInsurance());
            subProductInfo.put("futureValidity", bcProductEntity.isFutureValidity());

            if (validateFuture) {
                subProductInfo.put("greenButton", false);
                subProductInfo.put("scheduledServices", false);
            } else {
                subProductInfo.put("greenButton", bcProductEntity.isGreenButton());
                subProductInfo.put("scheduledServices", bcProductEntity.isScheduledServices());
            }

            polizaMap.putAll(subProductInfo);
        }
    }

    public LinkedHashMap getInfoPlate(String plate) {
        LOG.info("Entro a consultar servicio de placas");
        String urlRequest = endPointPlates.concat(pathPlate).concat("/".concat(plate));
        LOG.info("urlRequest: {}", urlRequest);
        var response = getWebClient().get().uri(urlRequest).
                header(API_KEY, endPointPlatesApiKey).retrieve().bodyToMono(LinkedHashMap.class).block();
        LOG.info("Respuesta del servicio de consultar placas: {}", (new Gson().toJson(response)));
        LinkedHashMap<String, String> responsePlate = (LinkedHashMap) response.get("data");
        if (responsePlate != null) {
            responsePlate.remove(PLATE_KEY);
        }
        return responsePlate;
    }

    public WebClient getWebClient() {
        return WebClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MIME_TYPE)
                .build();
    }
    private PolicyDTO badRequest(org.springframework.web.reactive.function.client.WebClientResponseException err){
        PolicyDTO policyDTO = new PolicyDTO();
        LOG.error(ErrorsCodeEnum.BAD_REQUEST.getDescription(), err);
        policyDTO.setStatus(String.valueOf(err.getStatusCode().value()));
        policyDTO.setPolicys(new ArrayList());
        return policyDTO;
    }
    private PolicyDTO internalServerError(Exception err) {
        PolicyDTO policyDTO = new PolicyDTO();
        LOG.error(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getDescription(), err);
        policyDTO.setStatus(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getCodeErrorHttp());
        policyDTO.setPolicys(new ArrayList());
        return policyDTO;
    }
    @Override
    @Cacheable(value = ":polizas:getPolizasBase64ToPDF", cacheManager = "getCachePolizasPDF", key = "{#soatRequest}", unless = CONDITION_NULL)
    public String getPolizasBase64ToPDF(SoatRequest soatRequest) {
        LOG.info("Entró a la implementación del servicio de descarga de PDF");

        String finalUrl = endPointPolizas.concat(POLIZAS_PDF)
                .concat(COMPANIA)
                .concat(soatRequest.getCompania()).concat(ENDOSO)
                .concat(soatRequest.getEndoso()).concat(NUMERO_POLIZA)
                .concat(soatRequest.getNumeroPoliza()).concat(RAMO)
                .concat(soatRequest.getRamo()).concat(RIESGO)
                .concat(soatRequest.getRiesgo()).concat(SECCION)
                .concat(soatRequest.getSeccion()).concat(SECU_POLIZA)
                .concat(soatRequest.getSecuPoliza()).concat(TIPO_POLIZA)
                .concat(soatRequest.getTipoPoliza()).concat(USUARIO)
                .concat(soatRequest.getUsuario());

        LOG.info("URL del servicio de poliza para descargar PDF: {}", finalUrl);

        LOG.info("Inicia llamado al servicio de póliza de descarga de PDF");
        Flux<DataBuffer> dataBufferFlux = getWebClient()
                .get()
                .uri(finalUrl)
                .header(API_KEY, endPointPolizasApiKey)
                .retrieve().bodyToFlux(DataBuffer.class);

        LOG.info("Inicia proceso de obtener los bytes del objeto de respuesta del servicio de póliza de descarga de PDF");
        byte[] pdfInBytes = getBytesFormDataBuffer(dataBufferFlux);
        LOG.info("Fin proceso de obtener los bytes del objeto de respuesta del servicio de póliza de descarga de PDF");

        int longitud = pdfInBytes.length;
        LOG.info("Tamaño en bytes de la respuesta del servicio de poólizas de descarga de PDF: {}", longitud);

        if (longitud < 300000) {
            LOG.error(ERROR_N01);
            throw BolivarBusinessException.builder().categoria(TipoErrorEnum.NEGOCIO)
                    .codigo("EN01")
                    .mensaje(ERROR_N01)
                    .errores(Arrays.asList(ExceptionDetailModel.builder().descripcion(ERROR_N01).build())).build();
        }

        return Base64.getEncoder().encodeToString(pdfInBytes);
    }
    private byte[] getBytesFormDataBuffer(Flux<DataBuffer> dataBufferFlux) {
        return DataBufferUtils.join(dataBufferFlux)
                .map(dataBuffer -> {
                    byte[] bytes = new byte[dataBuffer.readableByteCount()];
                    dataBuffer.read(bytes);
                    DataBufferUtils.release(dataBuffer);
                    return bytes;
                }).block();
    }

    public ResponseDTO<BaseDTO> getDeudaSimon(UserBasicInfoDTO userBasicInfoDTO, SimonDebtDTO simonDebtDTO) {
        LOG.info("Entró a la implementación del servicio consultar polizas transversal");
        ResponseDTO responseDTO = new ResponseDTO();
        String finalUrl = endPointPolizasTransversal.concat(DEBT_SIMON);
        ConsultDedtSimonRequest consultDedtSimonRequest = new ConsultDedtSimonRequest();
        consultDedtSimonRequest.setDocumentType(userBasicInfoDTO.getDocumentType());
        consultDedtSimonRequest.setIdentificationNumber(Integer.parseInt(userBasicInfoDTO.getDocument()));
        consultDedtSimonRequest.setReference(simonDebtDTO.reference);
        consultDedtSimonRequest.setOperationType(simonDebtDTO.operationType);
        consultDedtSimonRequest.setChannel(simonDebtDTO.channel);
        consultDedtSimonRequest.setInvoice(simonDebtDTO.invoice);
        ParamsDedtSimonRequest paramsDedtSimonRequest = new ParamsDedtSimonRequest(consultDedtSimonRequest);
        LOG.info("Url del servicio consultar deuda del cliente en simon: {}", finalUrl);
        try {
            LOG.info("Inicia llamado al servicio de consultar deuda polizas transversal");
            WebClient client = getWebClient();
            var responseService = client.post()
                    .uri(finalUrl)
                    .header(API_KEY, endPointPlatesApiKey)
                    .body(BodyInserters.fromValue(paramsDedtSimonRequest))
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
            LOG.info("Respuesta final del servicio: {}", (new Gson().toJson(responseService)));
            Gson gson = new Gson();
            String jsonResponse = responseService;
            ConsultarDeudaSimonResponse response = gson.fromJson(jsonResponse, ConsultarDeudaSimonResponse.class);
            responseDTO.setBody(response);
            return responseDTO;
        } catch (org.springframework.web.reactive.function.client.WebClientResponseException err) {
            LOG.error("Error en la respuesta del servicio externo: {}, Código de estado: {}, Detalles: {}",
                    ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getDescription(),
                    err.getStatusCode(),
                    err.getResponseBodyAsString(),
                    err);

            if (err.getStatusCode().value() == 200) {
                responseDTO.addError(new ErrorDTO(
                        "500",
                        "La respuesta superó el tamaño del buffer"
                ));
            } else {
                responseDTO.addError(new ErrorDTO(
                        String.valueOf(err.getStatusCode().value()),
                        err.getResponseBodyAsString()
                ));
            }
            return responseDTO;
        } catch (Exception ex) {
            LOG.error("Error inesperado en el servicio consultar deuda polizas transversal: {}", ex.getMessage(), ex);
            responseDTO.addError(new ErrorDTO(
                    ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getCode(),
                    "Error interno del servidor: " + ex.getMessage()
            ));
            return responseDTO;
        }
    }

    /**
     * Método común para ejecutar servicios de polizas y evitar duplicación de código
     */
    private ResponseDTO executePolizasService(String documentType, String document, String dateConsult, 
                                             String endPoint, String serviceName, boolean useDirectResponse) {
        LOG.info("Url del servicio sin parámetros: {}", endPoint);
        String finalUrl = endPoint.concat(pathPolicy).concat("?tipoDocumento=".concat(documentType)
                .concat("&numeroDocumento=".concat(document)).concat("&fechaCorte=".concat(dateConsult)));
        LOG.info("Url del servicio con parámetros: {}", finalUrl);
        PolicyDTO policyDTO;

        try {
            LOG.info("Inicia llamado al servicio de consultar {}", serviceName);
            var response = getWebClient().get()
                    .uri(finalUrl)
                    .header(API_KEY, endPointPolizasApiKey)
                    .header(X_OP, paramXOP)
                    .retrieve()
                    .bodyToMono(ArrayList.class)
                    .block();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate consultDate = LocalDate.parse(dateConsult, formatter);
            LocalDate currentDate = LocalDate.now();

            Boolean validateFuture = consultDate.isAfter(currentDate);

            policyDTO = this.validateService(response, validateFuture, document);
            
            if (useDirectResponse) {
                // Para V3: construir respuesta directamente para evitar problemas de classloader
                return buildDirectResponse(policyDTO);
            } else {
                // Para Future: usar ResponseBuilderCommonsAPI
                return new ResponseBuilderCommonsAPI(policyDTO).getResponseDTO();
            }
        } catch (org.springframework.web.reactive.function.client.WebClientResponseException err) {
            if (useDirectResponse) {
                LOG.error("Error WebClient en {}: {}", serviceName, err.getMessage());
                return buildErrorResponse();
            } else {
                policyDTO = this.badRequest(err);
                return new ResponseBuilderCommonsAPI(policyDTO).getResponseDTO();
            }
        } catch (Exception err) {
            if (useDirectResponse) {
                LOG.error("Error general en {}: {}", serviceName, err.getMessage());
                return buildErrorResponse();
            } else {
                policyDTO = this.internalServerError(err);
                return new ResponseBuilderCommonsAPI(policyDTO).getResponseDTO();
            }
        }
    }

    /**
     * Construye una respuesta directa para evitar problemas de classloader
     */
    private ResponseDTO buildDirectResponse(PolicyDTO policyDTO) {
        ResponseDTO responseDTO = new ResponseDTO();
        if (policyDTO != null && policyDTO.getPolicys() != null) {
            responseDTO.setBody((ArrayList) policyDTO.getPolicys());
            responseDTO.setHasErrors(false);
        } else {
            responseDTO.setBody(new ArrayList<>());
            responseDTO.setHasErrors(false);
        }
        return responseDTO;
    }

    /**
     * Construye una respuesta de error directa
     */
    private ResponseDTO buildErrorResponse() {
        ResponseDTO errorResponse = new ResponseDTO();
        errorResponse.setBody(new ArrayList<>());
        errorResponse.setHasErrors(true);
        return errorResponse;
    }


    public void setAseguradoSalud(LinkedHashMap<String, Object> world, String usuarioDocumento){
        List<LinkedHashMap<String, Object>> subMundos =
                (List<LinkedHashMap<String, Object>>) world.get(MOBILITY_SUB_WORLD);
        if (subMundos == null) {
            return;
        }

        subMundos.stream()
                .filter(sm -> SALUD_WORLD.equals(sm.get(SUBMUNDO)))
                .findFirst()
                .ifPresent(subMundo -> {
                    List<LinkedHashMap<String, Object>> riesgos =
                            (List<LinkedHashMap<String, Object>>) subMundo.get(MOBILITY_RIESGO_KEY);

                    boolean encontrado = false;
                    if (riesgos != null) {
                        encontrado = riesgos.stream()
                                .anyMatch(r -> usuarioDocumento.equals(r.get(MOBILITY_PLATE_KEY)));
                    }

                    subMundo.put("asegurado", encontrado);

                });

    }
}
