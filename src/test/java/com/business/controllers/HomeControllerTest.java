package com.business.controllers;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.business.entities.Product;
import com.business.services.ProductServices;

@WebMvcTest(controllers = HomeController.class)
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductServices productServices;

    @TestConfiguration
    static class TestConfig {
        @Bean
        InternalResourceViewResolver defaultViewResolver() {
            InternalResourceViewResolver resolver = new InternalResourceViewResolver();
            resolver.setPrefix("/");
            resolver.setSuffix(".html");
            return resolver;
        }
    }

    @Test
    void products_shouldReturnProductsView_withProductsInModel() throws Exception {
        List<Product> productList = new ArrayList<>();

        Product p1 = new Product();
        p1.setPid(1);
        p1.setPname("Item A");
        p1.setPprice(10.5);
        p1.setPdescription("Desc A");

        Product p2 = new Product();
        p2.setPid(2);
        p2.setPname("Item B");
        p2.setPprice(20.0);
        p2.setPdescription("Desc B");

        productList.add(p1);
        productList.add(p2);

        when(productServices.getAllProducts()).thenReturn(productList);

        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(view().name("Products"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("products", productList));

        verify(productServices, times(1)).getAllProducts();
    }

    @Test
    void products_shouldReturnProductsView_withEmptyList() throws Exception {
        List<Product> empty = Collections.emptyList();
        when(productServices.getAllProducts()).thenReturn(empty);

        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(view().name("Products"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("products", empty));

        verify(productServices, times(1)).getAllProducts();
    }
}
