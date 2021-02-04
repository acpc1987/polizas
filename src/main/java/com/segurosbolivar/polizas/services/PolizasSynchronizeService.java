package com.segurosbolivar.polizas.services;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.segurosbolivar.common.APIResponse;
import com.segurosbolivar.common.ApplicationUtils;
import com.segurosbolivar.common.ConstantesProfile;
import com.segurosbolivar.common.ErrorResponse;
import com.segurosbolivar.common.enumerations.ResponseType;
import com.segurosbolivar.polizas.converter.ProfileConverter;



@Service
public class PolizasSynchronizeService {
   /*  private static final Logger logger = (Logger) LoggerFactory.getLogger(ProfileSynchronizeService.class);

    @Autowired
    private ProfileService shoppingCarService;
    @Autowired
    private PlanService planService;
    @Autowired
    private ProductoCarritoService productoCarrritoService;
    @Autowired
    private PlanProductoService planProductoService;

    @Autowired
    private TipoUsuarioService tipoUsuarioService;

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private ParametroService parametroService;

    private List<Plan> planListRepository;
    private List<Plan> planList;
    private List<ProductoCarrito> productoListRepository;
    private List<ProductoCarrito> productoCarritoList;
    private List<ProductoCarrito> productoCarritoSincronizedList;
    private List<ProductAPIResponse> productApiResponseList;
    private List<PlanProducto> planProductAddList;
    private List<PlanProducto> planProductDeleteList;
    private List<TipoUsuario> tipoUsuarioList;
    private List<Parametro>  parametroList;
    private Plan plan;
    private Character activeStatus = Character
            .valueOf(Integer.toString(ConstantesProfile.ESTADO_ACTIVO_REGISTRO).charAt(0));

    public APIResponse syncronizeProductsAndPlanFromProfile() {
        APIResponse response = new APIResponse();
        try {
            final var allProducts = shoppingCarService.getAllProducts();
            productApiResponseList = allProducts.getResult();
            if (!productApiResponseList.isEmpty()) {
                parametroList = parametroService.getParametrosActivoAll();
                tipoUsuarioList = tipoUsuarioService.getAll();
                planListRepository = planService.getAll();
                productoListRepository = productoCarrritoService.getAllProductoCarrito();
                planList = new ArrayList<>();
                productoCarritoList = new ArrayList<>();
                addItems();
                savePlan(planList);
                saveProductoCarrito(productoCarritoList);
                savePlanProducto();
                deletePlanProduct();
                inactivePlan();
                inactiveProductoCarrito();
                response.setStatus(ConstantesProfile.OK_RESPONSE);
            } else {
                logger.info("No encontro registros en el servicios consulta del carrito de compras");
            }
        } catch (Exception e) {
            final String message = "Ocurrio un error actualizando la transaccion carrito";
            response.setMessages(e.getMessage());
            response.setError(new ErrorResponse(ResponseType.EXCEPTION.getValue(), ResponseType.EXCEPTION.getCode()));
            response.setStatus(ConstantesProfile.ERROR_RESPONSE);
            logger.info(
                    "Ocurrio un error inesperado en la sincronizacion de productos entre carrito compras y el modelo de datos ciencuadras ",
                    e);
        }
        return response;
    }

    private void addItems() {
        productApiResponseList.forEach(p -> {
            if (p.getTipo_numero() == ConstantesProfile.TIPO_ITEM_CARRITO_PLAN_ID) {
                addPlanList(p);
            } else if (p.getTipo_numero() == ConstantesProfile.TIPO_ITEM_CARRITO_PRODUCTO_ID) {
                addProductList(p);
            }
        });
    }

    private void addPlanList(ProductAPIResponse planAdd) {
        try {
            Parametro parametroTemp = getParametroByNombreCampoAndCodigoBD("proyecto",
                    planAdd.getProyecto_numero());
            planAdd.setProyecto_numero(parametroTemp.getValorNumero().toString());
            parametroTemp = getParametroByNombreCampoAndCodigoBD("tipo_plan",
                    planAdd.getTipo_plan_numero());
            planAdd.setTipo_plan_numero(parametroTemp.getValorNumero().toString());
            TipoUsuario tipoUsuario = getTipoUsuarioByCodigo(planAdd.getTipo_cliente_numero());
            planAdd.setTipo_cliente_numero(ApplicationUtils.getStringObject(tipoUsuario.getId()));
            Plan planTemp = ShoppinCarConverter.convertProductAPIResponseToPlanModel(planAdd);
            // validamos si exite en base se datos
            Optional<Plan> planRepositoryOptinal = planListRepository.stream()
                    .filter(pr -> pr.getCodigo() != null && pr.getCodigo().equals(planAdd.getCodigo())).findFirst();
            if (planRepositoryOptinal.isPresent()) {
                Plan planExist = planRepositoryOptinal.get();
                planTemp.setId(planExist.getId());
                planTemp.setCreatedDate(planExist.getCreatedDate());
                setLegacyData(planExist,planTemp);
            }
            planList.add(planTemp);
        } catch (Exception e) {
            logger.error("Error convirtiendo el objeto ProductoApi a planModel", e);
        }
    }


    public void setLegacyData(Plan legacyPlan, Plan savePlan){
        savePlan.setPublished(legacyPlan.getPublished());
        savePlan.setIlimit(legacyPlan.getIlimit());
        savePlan.setNumDiscounts(legacyPlan.getNumDiscounts());
        savePlan.setNumTour(legacyPlan.getNumTour());
        savePlan.setNumDestacados(legacyPlan.getNumDestacados());
        savePlan.setTypeadicional(legacyPlan.getTypeadicional());
        savePlan.setEs360(legacyPlan.getEs360());
        savePlan.setEsPersonaNatural(legacyPlan.getEsPersonaNatural());
    }

    private void addProductList(ProductAPIResponse productAdd) {
        try {
            Parametro parametroTemp = getParametroByNombreCampoAndCodigoBD("proyecto",
                    productAdd.getProyecto_numero());
            productAdd.setProyecto_numero(ApplicationUtils.getStringObject(parametroTemp.getValorNumero()));
            parametroTemp = getParametroByNombreCampoAndCodigoBD("categoria_producto",
                    productAdd.getCategoria_prod_numero());
            productAdd.setCategoria_prod_numero(ApplicationUtils.getIntegerObject(parametroTemp.getValorNumero()).toString());
            ProductoCarrito producto = ShoppinCarConverter.convertProductAPIResponseToProductoCarrito(productAdd);
            // validamos si exite en base se datos
            Optional<ProductoCarrito> productoRepositoryOptinal = productoListRepository.stream()
                    .filter(pr -> pr.getCodigo() != null && pr.getCodigo().equals(productAdd.getCodigo())).findFirst();
            if (productoRepositoryOptinal.isPresent()) {
                producto.setId(productoRepositoryOptinal.get().getId());
                producto.setFechaCreacion(productoRepositoryOptinal.get().getFechaCreacion());
            }
            productoCarritoList.add(producto);
        } catch (Exception e) {
            logger.error("Error convirtiendo el objeto ProductoApi a productoCarrito", e);
        }
    }

    private void addPlanProducto() throws Exception {
        List<ProductAPIResponse> planApiResponse = productApiResponseList.stream()
                .filter(p -> p.getTipo_numero() == ConstantesProfile.TIPO_ITEM_CARRITO_PLAN_ID)
                .collect(Collectors.toList());
        planListRepository = planService.getAll();
        productoCarritoSincronizedList = productoCarrritoService.getAllProductoCarrito();
        planProductAddList = new ArrayList<>();
        planProductDeleteList = new ArrayList<>();
        planApiResponse.forEach(pa -> {
            Optional<Plan> planRepositoryOptinal = planListRepository.stream()
                    .filter(pr -> pr.getCodigo() != null && pr.getCodigo().equals(pa.getCodigo())).findFirst();
            if (planRepositoryOptinal.isPresent()) {
                plan = planRepositoryOptinal.get();
                PlanProducto planProducto = new PlanProducto();
                planProducto.setPlanId(plan);
                try {
                    setPlanProductsByProduct(pa);
                } catch (Exception e) {
                    logger.error("Error asignando el listado de planes productos para guardar", e);
                }
            }
        });
    }

    private void setPlanProductsByProduct(ProductAPIResponse product) throws Exception {
        List<Parametro> codigosList = applicationUtils.getParametroList().stream()
                .filter(x -> x.getNombreCampo().equals("codigos_producto_carrito"))
                .sorted(Comparator.comparingInt(Parametro::getValorNumero)).collect(Collectors.toList());

        String paramCodigoFotos360 = codigosList.get(0).getCodigo();
        setProduct(paramCodigoFotos360, product.getCantidad_fotos_360_numero());
        String paramAscendidos = codigosList.get(1).getCodigo();
        setProduct(paramAscendidos, product.getCantidad_ascendido_numero());
        String paramDestacado = codigosList.get(2).getCodigo();
        setProduct(paramDestacado, product.getCantidad_destacado_numero());
        String paramAsesoraPrecio = codigosList.get(3).getCodigo();
        setProduct(paramAsesoraPrecio, product.getCantidad_asesora_precio_numero());
        String paramRecorrido3d = codigosList.get(4).getCodigo();
        setProduct(paramRecorrido3d, product.getCantidad_recorrido_3d_numero());
    }

    private void setProduct(String productoCode, int quantityProduct) throws Exception {
        PlanProducto planProducto = null;
        Date date = new Date();
        Optional<ProductoCarrito> productoByCodigo = productoCarritoSincronizedList.stream()
                .filter(x -> x.getCodigo().equals(productoCode)).findFirst();
        if (productoByCodigo.isPresent()) {
            ProductoCarrito productoCarrito = productoByCodigo.get();
            Optional<PlanProducto> planProductoOptinalExist = planProductoService
                    .getPlanProductoByPlanIdByProductoId(plan.getId(), productoCarrito.getId());
            planProducto = new PlanProducto();
            if (planProductoOptinalExist.isPresent()) {
                PlanProducto planProductoExist = planProductoOptinalExist.get();
                planProducto.setId(planProductoExist.getId());
                planProducto.setFechaCreacion(planProductoExist.getFechaCreacion());
            } else {
                planProducto.setFechaCreacion(date);
            }
            planProducto.setPlanId(plan);
            planProducto.setProductoId(productoCarrito);
            planProducto.setCantidad(quantityProduct);
            planProducto.setActivo(activeStatus);

            if (quantityProduct > 0) {
                planProductAddList.add(planProducto);
            } else if (quantityProduct == 0 && planProducto.getId() != null) {
                planProductDeleteList.add(planProducto);
            }
        }
    }

    private void deletePlanProduct() {
        if (!planProductDeleteList.isEmpty()) {
            planProductDeleteList.forEach(x -> {
                try {
                    planProductoService.delete(x.getId());
                } catch (Exception e) {
                    logger.info("Se presento un error eliminando los planes productos ");
                }
            });
        }
    }

    private void savePlan(List<Plan> planList) {
        try {
            if (planList != null &&  !planList.isEmpty()) {
                planService.saveAll(planList);
                applicationUtils.setPlanList(null);
            }
        } catch (Exception e) {
            logger.info("Se presento un error guardando los planes");
        }
    }

    private void saveProductoCarrito(List<ProductoCarrito> productoCarritoList) {
        try {
            if (productoCarritoList != null && !productoCarritoList.isEmpty()) {
                productoCarrritoService.saveAll(productoCarritoList);
                applicationUtils.setProductoCarritoListCache(null);
            }
        } catch (Exception e) {
            logger.info("Se presento un error guardando los productos ");
        }
    }

    private void inactivePlan() throws Exception{
        List<Plan> planInactiveList = new ArrayList<>();
        planListRepository.forEach(x -> {
            Optional<Plan> findFirst = planList.stream().filter(p -> p.getCodigo().equals(x.getCodigo())).findFirst();
            if (!findFirst.isPresent()){
                x.setActivo(ConstantesProfile.ESTADO_INACTIVO_REGISTRO);
                planInactiveList.add(x);
            }
        });
        if (!planInactiveList.isEmpty()) {
            planService.saveAll(planInactiveList);
            applicationUtils.setPlanList(null);
        }
        
    }

    private void inactiveProductoCarrito() throws Exception{
        List<ProductoCarrito> productoCarritoInactiveList = new ArrayList<>();
        productoListRepository.forEach(x -> {
            Optional<ProductoCarrito> findFirst = productoCarritoList.stream().filter(p -> p.getCodigo().equals(x.getCodigo())).findFirst();
            if (!findFirst.isPresent()){
                x.setActivo(ConstantesProfile.ESTADO_INACTIVO_REGISTRO);
                productoCarritoInactiveList.add(x);
            }
        });
        if (!productoCarritoInactiveList.isEmpty()) {
            productoCarrritoService.saveAll(productoCarritoInactiveList);
            applicationUtils.setProductoCarritoListCache(null);
        }
    }

    private void savePlanProducto() {
        try {
            addPlanProducto();
            if (!planProductAddList.isEmpty()) {
                planProductoService.saveAll(planProductAddList);
            }
        } catch (Exception e) {
            logger.info("Se presento un error guardando los planes productos ", e);
        }
    }

    private TipoUsuario getTipoUsuarioByCodigo(String codigo) throws Exception {
       Optional<TipoUsuario> tipoUuarioOptional = tipoUsuarioList.stream().filter(x -> x.getCodigo().equals(codigo)).findFirst();
        if (tipoUuarioOptional.isPresent()){
            return  tipoUuarioOptional.get();
        } else {
            return new TipoUsuario();
        }
    }

    public Parametro getParametroByNombreCampoAndCodigoBD(String nombreCampo, String codigo) throws Exception{
        Optional<Parametro> parametro = parametroList.stream().filter(x -> x.getNombreCampo().equals(nombreCampo) && x.getCodigo().equals(codigo)).findFirst();
        if (parametro.isPresent()) {
            return parametro.get();
        } else {
            return new Parametro();
        }
       } */
}
