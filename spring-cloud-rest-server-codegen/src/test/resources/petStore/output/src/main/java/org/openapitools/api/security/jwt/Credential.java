package org.openapitools.api.security.jwt;

import java.util.Objects;

public class Credential {

    private String login;
    private String password;


    public Credential login(String login) {
        this.login = login;
        return this;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}