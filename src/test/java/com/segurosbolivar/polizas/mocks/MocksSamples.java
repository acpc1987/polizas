package com.segurosbolivar.polizas.mocks;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import com.segurosbolivar.common.ConstantesPolizas;



import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
//import retrofit2.converter.scalars.ScalarsConverterFactory;
import retrofit2.mock.BehaviorDelegate;
import retrofit2.mock.MockRetrofit;
import retrofit2.mock.NetworkBehavior;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

public class MocksSamples {
    /* 
    public static Date actualDate = new Date();
    public static Integer PRODUCTO_360_ID = 1;
    public static Integer PRODUCTO_ASCENDIDOS_ID = 2;
    public static Integer PRODUCTO_DESTACADOS_ID = 3;
    public static Integer PRODUCTO_RECORRIDO_3D_ID = 4;
    public static Integer PRODUCTO_PRECIO_LINEA_ID = 5;
    public static Integer PLAN_M_ID = 27;
    public static Integer PLAN_S_ID = 28;
    public static Integer PLAN_DESTACADO_PN = 23;
    public static String NIT = "1234567890"; 



    
    public static Plan getPlanPL03(){
        final Plan plan = new Plan();
        plan.setId(PLAN_S_ID);
        plan.setCarritoId(1);
        plan.setCodigo("PL03");
        plan.setTitle("Plan S");
        plan.setDescription("Plan s descripcion");
        plan.setMonths(20);
        plan.setPrice(BigDecimal.valueOf(2000));
        plan.setPublished(1);
        plan.setNumPro(100);
        plan.setCreatedDate(actualDate);
        plan.setIlimit(0);
        plan.setCreatedBy("carrito-compras-ms");
        plan.setCurrency(1);
        plan.setTypePlan("general");
        plan.setNumDiscounts(0);
        plan.setNumTour(0);
        plan.setNumDestacados(0);
        plan.setTypeadicional(0);
        plan.setEs360(Short.valueOf("0"));
        plan.setEsPersonaNatural(Short.valueOf("0"));
        TipoUsuario tipoUsuarioid = new TipoUsuario();
        tipoUsuarioid.setId(1);
        plan.setProyectoNumero(1);
        plan.setTipoUsuarioId(tipoUsuarioid);
        plan.setTipoPlanNumero(1);
        plan.setImagenEstatica("ideal-");
        plan.setPorcentajeDescuentoNumero(Short.valueOf("20"));
        plan.setMonths(6);
        plan.setDescripcionValorPlan("precio plan");
        plan.setDescripcionTerminos("");
        plan.setCaracteristicasPlan("");
        plan.setEtiquetaPrecioDetalle("");
        plan.setEtiquetaVigenciaServicio("");
        plan.setDescripcionSuperiorDetalle("");
        plan.setCaracteristicasRelevantes("");
        plan.setTerminosDetalle("");
        plan.setSummaryTwo("");
        plan.setUpdatedDate(actualDate);
        plan.setPlanProductoList(getPlanProductoList());
        return plan;

    }
 */





    public static OkHttpClient client() {
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient client = new OkHttpClient.Builder().addInterceptor(interceptor).build();
        return client;

    }

}
