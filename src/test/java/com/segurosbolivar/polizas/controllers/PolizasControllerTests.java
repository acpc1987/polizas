package com.segurosbolivar.polizas.controllers;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.RandomStringUtils;
import org.junit.Test;
import org.junit.jupiter.api.MethodOrderer.Alphanumeric;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import retrofit2.Call;
import retrofit2.Response;

import com.segurosbolivar.PolizasServiceApplication;
import com.segurosbolivar.common.APIResponse;
import com.segurosbolivar.common.ApplicationUtils;
import com.segurosbolivar.common.ConstantesShoppingCar;
import com.segurosbolivar.common.enumerations.EstadoPortafolioProductoEnum;
import com.segurosbolivar.common.enumerations.ShoppingCarTransationStatus;

@RunWith(SpringRunner.class)
@SpringBootTest()
@AutoConfigureMockMvc
@TestMethodOrder(Alphanumeric.class)
public class PolizasControllerTests {/* 

    @Autowired
    private MockMvc mockMvc;
    private String ulrBase = ShoppingCarServiceApplication.PATH_SERVICE +  "/shoppingCarService/";
    private static String tokenMock = RandomStringUtils.random(20, true, true);
    private static String externalProductIdMock = RandomStringUtils.random(10, true, true);
    

//     @MockBean
//     ShoppingCarService shoppingCarSericeMock;
    @MockBean
    IPlanRepository planRepositoryMock;
    @MockBean
    IProductoCarritoRepository productoCarritoRepositoryMock;
    @MockBean
    IPlanProductoRepository planProductoRepositoryMock;
    @MockBean
    ITransaccionCarritoRepository transaccionCarritoRepositoryMock;
    @MockBean
    IPortafolioProductosUsuarioRepository portafolioProductosUsuarioRepositoryMock;
    @MockBean
    IUserPlanRepository userPlanRepository;
    @MockBean
    IPlanesAscendidosRepository planesAscendidosServiceRepositoryMock;
    @MockBean
    IPlanesDestacadosRepository planesDestacadosRepositoryMock;
    @MockBean
    ICreditosRepository creditosRepositoryMock;
    @MockBean
    ApplicationUtils applicationUtilsMock;
    @MockBean
    ITipoUsuarioRepository tipoUsuarioRepository;
    @MockBean
    IParametroRepository parametroRepositoryMock;
    @MockBean
    IUsuarioRepository usuarioRepositoryMock;
    @MockBean
    ITransaccionesGatewayPagosRepository transaccionesGatewayPagosRepository;
    @MockBean
    NaturalPersonIntegration naturalPersonIntegrationMock;

     @Test
     public void shoppingCarSyncronize1() throws Exception {
         int planid = 27;
         int productoCarritoid = 1;
         List<TipoUsuario> tipoUsuarioList = MocksSamples.getTipoUsuarioList();
         given(tipoUsuarioRepository.findAll()).willReturn(tipoUsuarioList);
         List<Plan> planList = MocksSamples.getPlanListSincronizacion();
         given(planRepositoryMock.findAllByCodigoNotNull()).willReturn(planList);
         given(planRepositoryMock.saveAll(planList)).willReturn(planList);
         List<ProductoCarrito> productoCarritoList = MocksSamples.getProductoListSincronizacion();
         given(productoCarritoRepositoryMock.getActiveAll()).willReturn(productoCarritoList);
         given(productoCarritoRepositoryMock.saveAll(productoCarritoList)).willReturn(productoCarritoList);
         List<PlanProducto> planProductoList = MocksSamples.getPlanProductoList();
         given(planProductoRepositoryMock.saveAll(planProductoList)).willReturn(planProductoList);
         PlanProducto pLanProducto = MocksSamples.getPlanProducto3(1, 3, ConstantesShoppingCar.PRODUCTO_FOTOS_360_CODE,
                 planid, productoCarritoid);
         given(planProductoRepositoryMock.getPlanProductoByPlanIdByProductoId(planid, productoCarritoid))
                 .willReturn(Optional.of(pLanProducto));
         doNothing().when(planProductoRepositoryMock).delete(pLanProducto);
         List<Parametro> parametros = MocksSamples.getParametros();
         given(parametroRepositoryMock.findByActivoAll(ConstantesShoppingCar.ESTADO_ACTIVO_REGISTRO))
                 .willReturn(parametros);
         given(applicationUtilsMock.getParametroList()).willReturn(parametros);
         mockMvc.perform(
                 MockMvcRequestBuilders.get(ulrBase + "shoppingCarSyncronize").accept(MediaType.APPLICATION_JSON))
                 .andExpect(status().isOk()).andReturn();
     }


    @Test
    public void shoppingCarSyncronize2() throws Exception {
        String  urlShopping = ConstantesShoppingCar.PARAM_STORE_KEY_URL_CAR_SHOPPING_SERVICE;
        ConstantesShoppingCar.PARAM_STORE_KEY_URL_CAR_SHOPPING_SERVICE = null;
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "shoppingCarSyncronize").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
        ConstantesShoppingCar.PARAM_STORE_KEY_URL_CAR_SHOPPING_SERVICE = urlShopping;
    }

   
    @Test
    public void getPlansByTipoUsuario() throws Exception {
         List<Plan> planlist = MocksSamples.getPlanList();
         given(planRepositoryMock.findPlanByTipoUsuarioCodigo("1")).willReturn(planlist);
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getPlansByTipoUsuario/1").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }

  
    @Test
    public void getAllProducts1() throws Exception {
        List<ProductoCarrito> productoList = MocksSamples.getProductoList();
        given(productoCarritoRepositoryMock.getActiveAll()).willReturn(productoList);
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getAllProducts").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }


    @Test
    public void getAllProducts2() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getAllProducts").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }


    @Test
    public void getAllProductsByGroup1() throws Exception {
        List<ProductoCarrito> productoList = MocksSamples.getProductoList();
        String codigo = ConstantesShoppingCar.PRODUCTO_FOTOS_360_CODE;
        given(productoCarritoRepositoryMock.getAllProductoCarritoByGruopId(codigo)).willReturn(productoList);
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getAllProductsByGroup/"+ codigo).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }


    @Test
    public void getAllProductsByGroup2() throws Exception {
        List<ProductoCarrito> productoList = MocksSamples.getProductoList();
        String codigo = "codigoNoExistente";
        given(productoCarritoRepositoryMock.getAllProductoCarritoByGruopId(ConstantesShoppingCar.PRODUCTO_FOTOS_360_CODE)).willReturn(productoList);
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getAllProductsByGroup/"+ codigo).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }

    @Test
    public void getProductByCodigo1() throws Exception {
        String codigo = ConstantesShoppingCar.PRODUCTO_DESTACADO_CODE;
        ProductoCarrito productoCarrito = MocksSamples.productoCarrito(1, codigo);
        given(productoCarritoRepositoryMock.getProductoCarritoByCodigo(codigo)).willReturn(Optional.of(productoCarrito));   
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getProductByCodigo/"+ codigo).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }


    @Test
    public void getProductByCodigo2() throws Exception {
        String codigo = "codigoNOExistente";
        ProductoCarrito productoCarrito = MocksSamples.productoCarrito(1, codigo);
        given(productoCarritoRepositoryMock.getProductoCarritoByCodigo(ConstantesShoppingCar.PRODUCTO_DESTACADO_CODE)).willReturn(Optional.of(productoCarrito));   
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getProductByCodigo/"+ codigo).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }

 
    @Test
    public void addProducts1() throws Exception {

        String product = "{ \"external_user_id\": 22222,  \"external_user_name\": \"Prueba usuario 3\", "+
                 "\"external_user_email\": \"prueba.user@nivelics.co\", "+
                 "\"external_user_phone\": \"+573213054221\",\"price\": 30000, \"product_id\": 188, "+
                 "\"quantity\": 4, \"external_product_id\": \""+externalProductIdMock+"\", \"observations\": { \"test_id\": 0  } }";
        mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "addProducts").contentType(MediaType.APPLICATION_JSON)
                .content(product).accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }
  
    @Test
    public void addProducts2() throws Exception {

        String product = "{ " + "\"external_user_id\": 22222, " + "\"external_user_name\": \"Prueba usuario 2\", "
                + "\"external_user_email\": \"prueba.user@nivelics.co\", "
                + "\"external_user_phone\": \"+573213054221\", " + "\"price\": 30000, " + "\"product_id\": 174, "
                + "\"quantity\": 4, " + "\"external_product_id\": \""+externalProductIdMock+"\", " + "\"observations\": { "
                + "   \"appointment_id\": 0, " + "    \"appointment_price\": 0, " + "    \"appointment_user_id\": 0 "
                + "} }";
        mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "addProducts").contentType(MediaType.APPLICATION_JSON)
                .content(product).accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }

    @Test
    public void deleteProducts() throws Exception {

        String product = "{ " + "\"external_user_id\": 22222, " + "\"product_id\": 164, "
                + "\"external_product_id\": \""+externalProductIdMock+"\" }";
        mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "deleteProducts").contentType(MediaType.APPLICATION_JSON)
                .content(product).accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }

 
    @Test
    public void getActualProductsByIdExternalUserId1() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getActualProductsByIdExternalUserId/22222")
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }



    @Test
    public void getActualProductsByIdExternalUserId2() throws Exception {
        String  urlShopping = ConstantesShoppingCar.PARAM_STORE_KEY_URL_CAR_SHOPPING_SERVICE;
        ConstantesShoppingCar.PARAM_STORE_KEY_URL_CAR_SHOPPING_SERVICE = null;
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getActualProductsByIdExternalUserId/22222")
        .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();;
        ConstantesShoppingCar.PARAM_STORE_KEY_URL_CAR_SHOPPING_SERVICE = urlShopping;    
   }  

    
    @Test
    public void saveTransactionShopping1() throws Exception {
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest1();
        given(transaccionCarritoRepositoryMock.save(transaccionCarrito)).willReturn(transaccionCarrito);
            String transaccion = "{ \"apellidos\": \"\", " + "\"correoElectronico\": \"\","
                            + "\"nombres\": \"Andres\"," + "\"numeroCelular\": \"\"," + "\"tipoDocumento\": 0,"
                            + "\"token\": \"" + tokenMock + "\","
                            + "\"transaccionCarritoDet\": [ { \"cantidad\": 4, \"itemId\": 27, \"tipo\": 1, \"valorTotal\": 10000 }, {\"padreId\": 27, \"cantidad\": 1, \"itemId\": 3, \"tipo\": 2, \"valorTotal\": 10000 }, {\"padreId\": 27, \"cantidad\": 2, \"itemId\": 4, \"tipo\": 2, \"valorTotal\": 10000 } ],"
                            + "\"usuarioId\": 61," + "\"valorTotal\": 1000 }";
            mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "saveTransactionShopping")
                            .contentType(MediaType.APPLICATION_JSON).content(transaccion)
                            .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }

  
    @Test
    public void saveTransactionShopping2() throws Exception {
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest2();
        given(transaccionCarritoRepositoryMock.save(transaccionCarrito)).willReturn(transaccionCarrito);
            String transaccion = "{ \"apellidos\": \"camelo\", " + "\"correoElectronico\": \"camelo@correo.com\","
                            + "\"nombres\": \"Andres\"," + "\"numeroCelular\": \"889999\"," + "\"tipoDocumento\": 1,"
                            + "\"token\": \"" + tokenMock + "NL\","
                            + "\"transaccionCarritoDet\": [ { \"cantidad\": 3, \"itemId\": 26, \"tipo\": 1, \"valorTotal\": 10000 }, {\"padreId\": 26, \"cantidad\": 1, \"itemId\": 1, \"tipo\": 2, \"valorTotal\": 10000 } ],"
                            + "\"usuarioId\": null," + "\"valorTotal\": 1000 }";
            mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "saveTransactionShopping")
                            .contentType(MediaType.APPLICATION_JSON).content(transaccion)
                            .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }

 
    @Test
    public void saveTransactionShopping3() throws Exception {
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest3();
        given(transaccionCarritoRepositoryMock.save(transaccionCarrito)).willReturn(transaccionCarrito);
            String transaccion = "{ \"apellidos\": \"camelo\", " + "\"correoElectronico\": \"camelo@correo.com\","
                            + "\"nombres\": \"Andres\"," + "\"numeroCelular\": \"889999\"," + "\"tipoDocumento\": 1,"
                            + "\"token\": \"" + tokenMock + "NC\","
                            + "\"usuarioId\": null," + "\"valorTotal\": 1000 }";
            mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "saveTransactionShopping")
                            .contentType(MediaType.APPLICATION_JSON).content(transaccion)
                            .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }
    

    @Test
    public void updateTransactionShopping1() throws Exception {
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest4();
        given(transaccionCarritoRepositoryMock.getByToken(tokenMock)).willReturn(Optional.of(transaccionCarrito));
        given(transaccionCarritoRepositoryMock.save(transaccionCarrito)).willReturn(transaccionCarrito);
        List<PortafolioProductoUsuario> produPortafolioProductoEmpty = MocksSamples.getProduPortafolioProductoUsuarioListEmpty();
        given(portafolioProductosUsuarioRepositoryMock.getByTipoProductoAndUsuarioAndEstadoOrderByFechaInicioVigencia(ConstantesShoppingCar.TIPO_ITEM_CARRITO_PLAN_ID,ConstantesShoppingCar.USUARIO_PROCESO_AUTOMATICO_ID,EstadoPortafolioProductoEnum.ACTIVO.getId())).willReturn(produPortafolioProductoEmpty);
        PortafolioProductoUsuario productoUSuario = MocksSamples.getProduPortafolioProductoUsuario(1,1,ConstantesShoppingCar.TIPO_ITEM_CARRITO_PLAN_ID,1);
        given(portafolioProductosUsuarioRepositoryMock.save(productoUSuario)).willReturn(productoUSuario);
        List<PortafolioProductoUsuario> produPortafolioProductoUsuarioList = MocksSamples.getProduPortafolioProductoUsuarioList();
        given(portafolioProductosUsuarioRepositoryMock.saveAll(produPortafolioProductoUsuarioList)).willReturn(produPortafolioProductoUsuarioList);
        UserPlan userPlanTest = MocksSamples.getUserPlanTest();
        given(userPlanRepository.save(userPlanTest)).willReturn(userPlanTest);
        List<Plan> planlist = MocksSamples.getPlanList();
        given(applicationUtilsMock.getPlanListCache()).willReturn(planlist);
        List<ProductoCarrito> productoList = MocksSamples.getProductoList();
        given(applicationUtilsMock.getProductoCarritoListCache()).willReturn(productoList);
        List<Creditos> precioEnlinea = MocksSamples.getCreditosList();
        given(creditosRepositoryMock.saveAll(precioEnlinea)).willReturn(precioEnlinea);
        List<PlanesDestacados> destacados = MocksSamples.getDestacadosList();
        given(planesDestacadosRepositoryMock.saveAll(destacados)).willReturn(destacados);
        List<PlanesAscendidos> ascendidos = MocksSamples.getAscendidosList();
        given(planesAscendidosServiceRepositoryMock.saveAll(ascendidos)).willReturn(ascendidos);
        ProductoCarrito productoCarrito = MocksSamples.productoCarrito(1, ConstantesShoppingCar.PRODUCTO_DESTACADO_CODE);
        given(productoCarritoRepositoryMock.findById(1)).willReturn(Optional.of(productoCarrito));  
        Plan plan = MocksSamples.getPlanPL03();
        given(planRepositoryMock.findById(plan.getId()) ).willReturn(Optional.of(plan)); 
        Usuario usuario = MocksSamples.getUsuario();
        given(usuarioRepositoryMock.findById(usuario.getId()) ).willReturn(Optional.of(usuario)); 
        TransaccionesGatewayPagos transaccionesGP = MocksSamples.getTransaccionesGatewayPagos(tokenMock);
        given(transaccionesGatewayPagosRepository.save(transaccionesGP)).willReturn(transaccionesGP);
        ActiveProductNaturalPersonAPIRequest requestBody = new ActiveProductNaturalPersonAPIRequest();
        requestBody.setId_inmueble(1234);
        requestBody.setToken(transaccionCarrito.getToken());
        APIResponse response = new APIResponse();
        response.setMessages("");
        response.setStatus("ok");
        given(naturalPersonIntegrationMock.activeProductNaturalPerson("https://dev-api-backend.ciencuadras.com/dev/natural-person/", requestBody)).willReturn(response);
         NaturalPersonAPI naturalPerson = MocksSamples.getNaturalPerson();
         requestBody.setId_inmueble(1234);
         requestBody.setToken(transaccionCarrito.getToken());
         Call<ActiveProductNaturalPersonAPIResponse> activeProductNaturalPerson = naturalPerson.activeProductNaturalPerson(requestBody);
         Response<ActiveProductNaturalPersonAPIResponse> execute = activeProductNaturalPerson.execute();
         execute.body();

        String transaccion = "{  \"sub_total\": 80000,"
        + "  \"total\": 40000,"
        + "       \"external_user_id\": \"5555555\","
        + "        \"external_user_name\": \"Danny\","
        + "        \"external_user_email\": \"danny.gomez@nivelics.co\","
        + "        \"external_user_phone\": \"+573213054221\","
        + "        \"external_product_id\": null,"
        + "        \"token\": \""+tokenMock+"\","
        + "        \"discount_portal\": 4000,"
        + "        \"start_date_discount_portal\": \"2020-09-25 04:08:00\","
        + "        \"end_date_discount_portal\": \"2020-09-29 04:08:00\","
        + "        \"type_discount_portal\": \"PORCENTAJE\","
        + "        \"value_discount_portal\": 20,"
        + "        \"discount_bono\": 36000,"
        + "        \"paid_at\": \"2020-03-27 10:44:34\","
        + "        \"status\": \"Efectivas\","
        + "        \"paid_type\": \"PSE\","
        + "        \"paid_status\": \"Efectivas\","
        + "        \"authorization_code\": null,"
        + "        \"transaction_code\": \"PSE-7514\","
        + "        \"trazability_code\": \"1751987\","
        + "        \"ticket_code\": null,"
        + "        \"code_bonos\": [ \"tq1\" ],"
        + "        \"productos\": [ {"
        + "                 \"sub_total\": 30000,"
        + "                \"total\": 3000,"
        + "                \"bono_type\": \"GENERAL\","
        + "                \"bono_type_discount\": \"PORCENTAJE\","
        + "                \"bono_value_discount\": 90,"
        + "                \"value_bono\": 27000,"
        + "                \"code_bono\": \"tq1\","
        + "                \"quantity\": 1,"
        + "                 \"observations\": { \"proyectoId\": \"1\" ,\"inmuebleId\": 1234, \"item\": 23, \"tipoItem\": 1  },"
        + "                \"me_old\": null"
        + "            },{"
        + "                \"sub_total\": 30000,"
        + "                \"total\": 5000,"
        + "                \"bono_type\": \"GENERAL\","
        + "                \"bono_type_discount\": \"PORCENTAJE\","
        + "                \"bono_value_discount\": 90,"
        + "                \"value_bono\": 27000,"
        + "                \"code_bono\": \"tq1\","
        + "                \"quantity\": 1,"
        + "                 \"observations\": { \"proyectoId\": \"1\" ,\"inmuebleId\": 0, \"item\": 3, \"tipoItem\": 2  },"
        + "                \"me_old\": null"
        + "            } ] }";
        mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "updateTransactionShopping")
                .contentType(MediaType.APPLICATION_JSON).content(transaccion).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }


    @Test
    public void updateTransactionShopping2() throws Exception {
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest2();
        given(transaccionCarritoRepositoryMock.getByToken(tokenMock)).willReturn(Optional.of(transaccionCarrito));
        given(transaccionCarritoRepositoryMock.save(transaccionCarrito)).willReturn(transaccionCarrito);
        List<PortafolioProductoUsuario> produPortafolioProductoEmpty = MocksSamples.getProduPortafolioProductoUsuarioListEmpty();
        given(portafolioProductosUsuarioRepositoryMock.getByTipoProductoAndUsuarioAndEstadoOrderByFechaInicioVigencia(ConstantesShoppingCar.TIPO_ITEM_CARRITO_PLAN_ID,ConstantesShoppingCar.USUARIO_PROCESO_AUTOMATICO_ID,EstadoPortafolioProductoEnum.ACTIVO.getId())).willReturn(produPortafolioProductoEmpty);
        PortafolioProductoUsuario productoUSuario = MocksSamples.getProduPortafolioProductoUsuario(1,1,ConstantesShoppingCar.TIPO_ITEM_CARRITO_PLAN_ID,1);
        given(portafolioProductosUsuarioRepositoryMock.save(productoUSuario)).willReturn(productoUSuario);
        List<PortafolioProductoUsuario> produPortafolioProductoUsuarioList = MocksSamples.getProduPortafolioProductoUsuarioList();
        given(portafolioProductosUsuarioRepositoryMock.saveAll(produPortafolioProductoUsuarioList)).willReturn(produPortafolioProductoUsuarioList);
        UserPlan userPlanTest = MocksSamples.getUserPlanTest();
        given(userPlanRepository.save(userPlanTest)).willReturn(userPlanTest);
        List<Plan> planlist = MocksSamples.getPlanList();
        given(applicationUtilsMock.getPlanListCache()).willReturn(planlist);
        List<ProductoCarrito> productoList = MocksSamples.getProductoList();
        given(applicationUtilsMock.getProductoCarritoListCache()).willReturn(productoList);
        List<Creditos> precioEnlinea = MocksSamples.getCreditosList();
        given(creditosRepositoryMock.saveAll(precioEnlinea)).willReturn(precioEnlinea);
        List<PlanesDestacados> destacados = MocksSamples.getDestacadosList();
        given(planesDestacadosRepositoryMock.saveAll(destacados)).willReturn(destacados);
        List<PlanesAscendidos> ascendidos = MocksSamples.getAscendidosList();
        given(planesAscendidosServiceRepositoryMock.saveAll(ascendidos)).willReturn(ascendidos);
        ProductoCarrito productoCarrito = MocksSamples.productoCarrito(3, ConstantesShoppingCar.PRODUCTO_DESTACADO_CODE);
        given(productoCarritoRepositoryMock.findById(3)).willReturn(Optional.of(productoCarrito));  
        String transaccion = "{  \"sub_total\": 80000,"
        + "  \"total\": 40000,"
        + "       \"external_user_id\": \"5555555\","
        + "        \"external_user_name\": \"Danny\","
        + "        \"external_user_email\": \"danny.gomez@nivelics.co\","
        + "        \"external_user_phone\": \"+573213054221\","
        + "        \"external_product_id\": null,"
        + "        \"token\": \""+tokenMock+"\","
        + "        \"discount_portal\": 4000,"
        + "        \"start_date_discount_portal\": \"2020-09-25 04:08:00\","
        + "        \"end_date_discount_portal\": \"2020-09-29 04:08:00\","
        + "        \"type_discount_portal\": \"PORCENTAJE\","
        + "        \"value_discount_portal\": 20,"
        + "        \"discount_bono\": 36000,"
        + "        \"paid_at\": \"2020-03-27 10:44:34\","
        + "        \"status\": \"Efectivas\","
        + "        \"paid_type\": \"PSE\","
        + "        \"paid_status\": \"Efectivas\","
        + "        \"authorization_code\": null,"
        + "        \"transaction_code\": \"PSE-7514\","
        + "        \"trazability_code\": \"1751987\","
        + "        \"ticket_code\": null,"
        + "        \"code_bonos\": [ \"tq1\" ],"
        + "        \"productos\": [ {"
        + "                 \"sub_total\": 30000,"
        + "                \"total\": 3000,"
        + "                \"bono_type\": \"GENERAL\","
        + "                \"bono_type_discount\": \"PORCENTAJE\","
        + "                \"bono_value_discount\": 90,"
        + "                \"value_bono\": 27000,"
        + "                \"code_bono\": \"tq1\","
        + "                \"quantity\": 1,"
        + "                 \"observations\": { \"proyectoId\": \"1\"   },"
        + "                \"me_old\": null"
        + "            } ] }";
        mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "updateTransactionShopping")
                .contentType(MediaType.APPLICATION_JSON).content(transaccion).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }

  
    @Test
    public void discountUserProductsUsed1() throws Exception {
        Integer tipoProductoProducto = ConstantesShoppingCar.TIPO_ITEM_CARRITO_PRODUCTO_ID;
        Integer productoId = 1;
        PortafolioProductoUsuario productoUsuario = MocksSamples.getProduPortafolioProductoUsuario(1,1,tipoProductoProducto,productoId);
        List<PortafolioProductoUsuario> produPortafolioProductoUsuarioList = MocksSamples.getProduPortafolioProductoUsuarioList();
        given(portafolioProductosUsuarioRepositoryMock.getByTipoProductoAndProductoIdAndUsuarioAndEstadoOrderByFechaInicioVigencia(productoUsuario.getTipoProductoPortafolioId(),productoUsuario.getProductoId(),productoUsuario.getUsuarioId(),productoUsuario.getEstadoPortafolioProductoId())).willReturn(produPortafolioProductoUsuarioList);
        doNothing().when(portafolioProductosUsuarioRepositoryMock).updateByCantidadUsuadaAndCantidadById(1,ConstantesShoppingCar.USUARIO_PROCESO_AUTOMATICO_ID, new Date(), 1);
        String payload = "?cantidad=1&tipoProductoCarritoId=2&productoId=1&usuarioActualizacionId=62&usuarioId=61";
        mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "discountUserProductsUsed"+payload)
                            .contentType(MediaType.APPLICATION_JSON)
                            .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }

    @Test
    public void discountUserProductsUsed2() throws Exception {
        Integer tipoProductoProducto = ConstantesShoppingCar.TIPO_ITEM_CARRITO_PRODUCTO_ID;
        Integer productoId = 1;
        PortafolioProductoUsuario productoUsuario = MocksSamples.getProduPortafolioProductoUsuario(1,100,tipoProductoProducto,productoId);
        List<PortafolioProductoUsuario> produPortafolioProductoUsuarioList = MocksSamples.getProduPortafolioProductoUsuarioList();
        given(portafolioProductosUsuarioRepositoryMock.getByTipoProductoAndProductoIdAndUsuarioAndEstadoOrderByFechaInicioVigencia(productoUsuario.getTipoProductoPortafolioId(),productoUsuario.getProductoId(),productoUsuario.getUsuarioId(),productoUsuario.getEstadoPortafolioProductoId())).willReturn(produPortafolioProductoUsuarioList);
        doNothing().when(portafolioProductosUsuarioRepositoryMock).updateByCantidadUsuadaAndCantidadById(1,ConstantesShoppingCar.USUARIO_PROCESO_AUTOMATICO_ID, new Date(), 1);
            String payload = "?cantidad=100&tipoProductoCarritoId=2&productoId=3&usuarioActualizacionId=62&usuarioId=8888";
            mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "discountUserProductsUsed"+payload)
                            .contentType(MediaType.APPLICATION_JSON)
                            .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }
 
    @Test
    public void discountUserProductsUsedRecursively1() throws Exception {
        Integer tipoProductoProducto = ConstantesShoppingCar.TIPO_ITEM_CARRITO_PRODUCTO_ID;
        Integer productoId = 1;
        PortafolioProductoUsuario productoUsuario = MocksSamples.getProduPortafolioProductoUsuario(1,1,tipoProductoProducto,productoId);
        List<PortafolioProductoUsuario> produPortafolioProductoUsuarioList = MocksSamples.getProduPortafolioProductoUsuarioList();
        given(portafolioProductosUsuarioRepositoryMock.getByTipoProductoAndProductoIdAndUsuarioAndEstadoOrderByFechaInicioVigencia(productoUsuario.getTipoProductoPortafolioId(),productoUsuario.getProductoId(),productoUsuario.getUsuarioId(),productoUsuario.getEstadoPortafolioProductoId())).willReturn(produPortafolioProductoUsuarioList);
        given(portafolioProductosUsuarioRepositoryMock.saveAll(produPortafolioProductoUsuarioList)).willReturn(produPortafolioProductoUsuarioList);
        String payload = "?cantidad=2&tipoProductoCarritoId=2&productoId=1&usuarioActualizacionId=62&usuarioId=61";
            mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "discountUserProductsUsedRecursively"+payload)
                            .contentType(MediaType.APPLICATION_JSON)
                            .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }




    @Test
    public void discountUserProductsUsedRecursively2() throws Exception {
        Integer tipoProductoProducto = ConstantesShoppingCar.TIPO_ITEM_CARRITO_PRODUCTO_ID;
        Integer productoId = 1;
        PortafolioProductoUsuario productoUsuario = MocksSamples.getProduPortafolioProductoUsuario(1,1,tipoProductoProducto,productoId);
        List<PortafolioProductoUsuario> produPortafolioProductoUsuarioList = MocksSamples.getProduPortafolioProductoUsuarioList();
        given(portafolioProductosUsuarioRepositoryMock.getByTipoProductoAndProductoIdAndUsuarioAndEstadoOrderByFechaInicioVigencia(productoUsuario.getTipoProductoPortafolioId(),productoUsuario.getProductoId(),productoUsuario.getUsuarioId(),productoUsuario.getEstadoPortafolioProductoId())).willReturn(produPortafolioProductoUsuarioList);
        given(portafolioProductosUsuarioRepositoryMock.saveAll(produPortafolioProductoUsuarioList)).willReturn(produPortafolioProductoUsuarioList);
        String payload = "?cantidad=8&tipoProductoCarritoId=2&productoId=1&usuarioActualizacionId=62&usuarioId=61";
            mockMvc.perform(MockMvcRequestBuilders.post(ulrBase + "discountUserProductsUsedRecursively"+payload)
                            .contentType(MediaType.APPLICATION_JSON)
                            .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }
  
    @Test
    public void getTransaccionCarritoByToken1() throws Exception {
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest1();
        transaccionCarrito.setToken(tokenMock);
        given(transaccionCarritoRepositoryMock.getByToken(tokenMock)).willReturn(Optional.of(transaccionCarrito));
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getTransaccionCarritoByToken/"+tokenMock+"").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }

     
    @Test
    public void getTransaccionCarritoByToken2() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getTransaccionCarritoByToken/"+tokenMock+"").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }


 
    @Test
    public void getTransaccionCarritoByToken3() throws Exception {
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest1();
        transaccionCarrito.setToken(tokenMock);
        transaccionCarrito.setEstadoTransaccionId(null);
        given(transaccionCarritoRepositoryMock.getByToken(tokenMock)).willReturn(Optional.of(transaccionCarrito));
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getTransaccionCarritoByToken/"+tokenMock+"").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn();
    }

   
    @Test
    public void deleteTransactionShoppingByToken1() throws Exception {
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest1();
        transaccionCarrito.setToken(tokenMock);
        given(transaccionCarritoRepositoryMock.getByToken(tokenMock)).willReturn(Optional.of(transaccionCarrito));
        doNothing().when(transaccionCarritoRepositoryMock).delete(transaccionCarrito);
        mockMvc.perform(MockMvcRequestBuilders.delete(ulrBase + "deleteTransactionShoppingByToken/"+tokenMock+"")
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }

    @Test
    public void deleteTransactionShoppingByToken2() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete(ulrBase + "deleteTransactionShoppingByToken/"+tokenMock+"")
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }



    @Test
    public void getBasePaymentByUserId1() throws Exception {
        Integer usuarioId = ConstantesShoppingCar.USUARIO_PROCESO_AUTOMATICO_ID;
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest1();
        transaccionCarrito.setToken(tokenMock);
        given(transaccionCarritoRepositoryMock.getMoreRecentBasePaymentByUserId(usuarioId)).willReturn(Optional.of(transaccionCarrito));
        ProductoCarrito productoCarrito = MocksSamples.productoCarrito(2, ConstantesShoppingCar.PRODUCTO_DESTACADO_CODE);
        given(productoCarritoRepositoryMock.findById(productoCarrito.getId())).willReturn(Optional.of(productoCarrito));
        Plan plan = MocksSamples.getPlanPL02();
        given(planRepositoryMock.findById(plan.getId())).willReturn(Optional.of(plan));
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getBasePaymentByUserId/"+usuarioId)
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }
    



    @Test
    public void getBasePaymentByUserId2() throws Exception {
        Integer usuarioId = ConstantesShoppingCar.USUARIO_PROCESO_AUTOMATICO_ID;
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest2();
        transaccionCarrito.setToken(tokenMock);
        given(transaccionCarritoRepositoryMock.getMoreRecentBasePaymentByUserId(usuarioId)).willReturn(Optional.of(transaccionCarrito));
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getBasePaymentByUserId/"+usuarioId)
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }

    @Test
    public void getBasePaymentByUserId3() throws Exception {
        Integer usuarioId = ConstantesShoppingCar.USUARIO_PROCESO_AUTOMATICO_ID;
        TransaccionCarrito transaccionCarrito = MocksSamples.getTransaccionCarritoTest1();
        transaccionCarrito.setToken(tokenMock);
        given(transaccionCarritoRepositoryMock.getMoreRecentBasePaymentByUserId(usuarioId)).willReturn(Optional.of(transaccionCarrito));
        ProductoCarrito productoCarrito = MocksSamples.productoCarrito(2, ConstantesShoppingCar.PRODUCTO_DESTACADO_CODE);
        given(productoCarritoRepositoryMock.findById(productoCarrito.getId())).willReturn(Optional.of(productoCarrito));
        Plan plan = MocksSamples.getPlanPL05();
        given(planRepositoryMock.findById(plan.getId())).willReturn(Optional.of(plan));
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getBasePaymentByUserId/"+usuarioId)
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }


  
    @Test
    public void getBasePaymentByUserId4() throws Exception {
        Integer usuarioId = ConstantesShoppingCar.USUARIO_PROCESO_AUTOMATICO_ID;
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "getBasePaymentByUserId/"+usuarioId)
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }



    @Test
    public void sendEmailAP1() throws Exception {
        String payload = "?statusId="+ShoppingCarTransationStatus.EFECTIVAS.getId()+
                "&email=correo@segurosbolivar.com&avaluoId=100&downLoadLink=X&publishPropertyLink=X&homeLink=X&homeAppraisal=X";
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "sendEmailAP"+ payload)
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }


    @Test
    public void sendEmailAP2() throws Exception {
        String payload = "?statusId="+ShoppingCarTransationStatus.PAGO_RECHAZADO.getId()+
                "&email=correo@segurosbolivar.com&avaluoId=100&downLoadLink=X&publishPropertyLink=X&homeLink=X&homeAppraisal=X";
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "sendEmailAP"+ payload)
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    }


    @Test
    public void sendEmailAP3() throws Exception {
        String payload = "?statusId="+ShoppingCarTransationStatus.PAGO_PENDIENTE.getId()+
                "&email=correo@segurosbolivar.com&avaluoId=100&downLoadLink=X&publishPropertyLink=X&homeLink=X&homeAppraisal=X";
        mockMvc.perform(MockMvcRequestBuilders.get(ulrBase + "sendEmailAP"+ payload)
                .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andReturn();
    } */

}
