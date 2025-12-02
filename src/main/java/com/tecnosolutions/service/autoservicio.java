package com.tecnosolutions.service;

import com.tecnosolutions.dao.usuariodao;
import com.tecnosolutions.model.usuario;

public class autoservicio {

    private usuariodao usuariodao = new usuariodao();

    public usuario autenticar(String username, String password) {
        return usuariodao.login(username, password);
    }
}