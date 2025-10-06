package com.business.controllers;

import com.business.entities.User;
import com.business.services.UserServices;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserServices services;

    @Test
    void updateUser_redirectsAndDelegatesToService() throws Exception {
        String uname = "John Doe";
        String uemail = "john@example.com";
        String upassword = "secret";
        String unumber = "1234567890";

        mockMvc.perform(get("/updatingUser/{id}", 7)
                        .param("uname", uname)
                        .param("uemail", uemail)
                        .param("upassword", upassword)
                        .param("unumber", unumber))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/services"));

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        ArgumentCaptor<Integer> idCaptor = ArgumentCaptor.forClass(Integer.class);

        verify(services).updateUser(userCaptor.capture(), idCaptor.capture());

        User capturedUser = userCaptor.getValue();
        Integer capturedId = idCaptor.getValue();

        assertThat(capturedId).isEqualTo(7);
        assertThat(capturedUser.getUname()).isEqualTo(uname);
        assertThat(capturedUser.getUemail()).isEqualTo(uemail);
        assertThat(capturedUser.getUpassword()).isEqualTo(upassword);
        assertThat(capturedUser.getUnumber()).isEqualTo(Long.valueOf(unumber));
    }
}
