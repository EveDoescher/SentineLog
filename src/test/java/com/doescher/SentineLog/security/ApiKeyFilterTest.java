package com.doescher.SentineLog.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.PrintWriter;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApiKeyFilterTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private FilterChain filterChain;

    @Mock
    private PrintWriter printWriter;

    @InjectMocks
    private ApiKeyFilter apiKeyFilter;

    @BeforeEach
    void setup(){
        ReflectionTestUtils.setField(apiKeyFilter, "apiSecret", "secret-password-123");
    }

    @Test
    void devePermitirAcessoComChaveCorreta() throws Exception{
        when(request.getRequestURI()).thenReturn("/api/logs");
        when(request.getHeader("x-api-key")).thenReturn("secret-password-123");

        apiKeyFilter.doFilterInternal(request, response, filterChain);

        verify(filterChain, times(1)).doFilter(request, response);
        verify(response, never()).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }

    @Test
    void deveBloquearAcessoComChaveIncorreta() throws Exception{
        when(request.getRequestURI()).thenReturn("/api/logs");
        when(request.getHeader("x-api-key")).thenReturn("incorrect-password");
        when(response.getWriter()).thenReturn(printWriter);

        apiKeyFilter.doFilterInternal(request, response, filterChain);

        verify(filterChain, never()).doFilter(request, response);
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }

    @Test
    void deveBloquearAcessoSemChave() throws Exception{
        when(request.getRequestURI()).thenReturn("/api/logs");
        when(request.getHeader("x-api-key")).thenReturn(null);
        when(response.getWriter()).thenReturn(printWriter);

        apiKeyFilter.doFilterInternal(request, response, filterChain);

        verify(filterChain, never()).doFilter(request, response);
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }

    @Test
    void deveLiberarAcessoSwaggerSemSenha() throws Exception{
        when(request.getRequestURI()).thenReturn("/swagger-ui/index.html");

        apiKeyFilter.doFilterInternal(request, response, filterChain);

        verify(filterChain, times(1)).doFilter(request, response);
        verify(response, never()).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }
}