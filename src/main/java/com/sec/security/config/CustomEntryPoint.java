package com.sec.security.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;

/**
 * CustomEntryPoint maneja las peticiones que fallan la autenticación.
 *
 * <p>Cuando una petición no autenticada intenta acceder a un recurso protegido, esta
 * implementación añade un encabezado informativo y responde con HTTP 401 (UNAUTHORIZED).
 *
 * <p>Registrar esta clase como entry point en la configuración de Spring Security para
 * controlar las respuestas a intentos de acceso no autorizados.
 */
public class CustomEntryPoint implements AuthenticationEntryPoint {
    /**
     * Maneja el caso en que una petición necesita autenticación pero no la tiene.
     *
     * @param httpServletRequest  la solicitud HTTP entrante
     * @param httpServletResponse la respuesta HTTP que será enviada al cliente
     * @param e                   la excepción de autenticación que provocó la entrada aquí
     * @throws IOException      si ocurre un error de E/S al escribir la respuesta
     * @throws ServletException si ocurre un error relacionado con el servlet
     */
    @Override
    public void commence(
            HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse,
            AuthenticationException e)
            throws IOException, ServletException {

        httpServletResponse
                .addHeader("message", "Luke, I am your father!");
        httpServletResponse
                .sendError(HttpStatus.UNAUTHORIZED.value());
    }
}
