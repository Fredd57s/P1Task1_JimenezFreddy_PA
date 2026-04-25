package com.task.P1Task1_JimenezFreddy.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class CustomRequestInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("\n--- [INTERCEPTOR: preHandle] ---");
        System.out.println("Solicitud entrante a URI: " + request.getRequestURI());

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println(" Acceso Denegado: Falta token de autenticación.");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false; // Bloquea la petición
        }

        request.setAttribute("startTime", System.currentTimeMillis());

        return true; // Continúa hacia el controlador
    }
    // Se ejecuta DESPUÉS del controlador, pero ANTES de enviar la respuesta final al cliente
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, org.springframework.web.servlet.ModelAndView modelAndView) throws Exception {
        // 4. Caso de Uso: Mutar la respuesta o inyectar cabeceras extra
        System.out.println("--- [INTERCEPTOR: postHandle] ---");
        System.out.println("Controlador finalizó. Inyectando cabecera de seguridad...");

        // Agregamos una cabecera para que el cliente sepa qué versión de la API está consumiendo
        response.addHeader("X-API-Version", "v1.0.0");
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        long startTime = (Long) request.getAttribute("startTime");
        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        System.out.println("--- [INTERCEPTOR: afterCompletion] ---");
        System.out.println(" Petición completada. Tiempo de ejecución: " + executionTime + " ms\n");
    }
}