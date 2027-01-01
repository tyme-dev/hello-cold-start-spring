package com.example.hello;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.RETURNS_SELF;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import com.microsoft.azure.functions.HttpRequestMessage;
import com.microsoft.azure.functions.HttpResponseMessage;
import com.microsoft.azure.functions.HttpStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class HelloFunctionTest {

    @Autowired
    private HelloFunction function;

    @Test
    @SuppressWarnings("unchecked")
    void respondsWithHelloWorldJson() {
        HttpRequestMessage<Optional<String>> request = mock(HttpRequestMessage.class);
        HttpResponseMessage.Builder builder = mock(HttpResponseMessage.Builder.class, RETURNS_SELF);
        HttpResponseMessage response = mock(HttpResponseMessage.class);
        when(request.createResponseBuilder(any(HttpStatus.class))).thenReturn(builder);
        when(builder.build()).thenReturn(response);

        assertThat(function.hello(request)).isSameAs(response);

        verify(request).createResponseBuilder(HttpStatus.OK);
        verify(builder).header("Content-Type", "application/json");
        verify(builder).body("{\"message\":\"Hello, World!\"}");
    }
}
