package com.hernandezcollado;

import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {

        Persona p = new Persona("Paco", "Martin", 25, "paco@gmail.com");

        Gson gson = new Gson();
        String json = gson.toJson(p);
        System.out.println(json);

    }
}