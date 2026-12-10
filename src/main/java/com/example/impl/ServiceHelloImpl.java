package com.example.impl;

import com.example.api.ServiceHello;
import com.example.model.Personne;
import jakarta.jws.WebService;

@WebService(
        serviceName = "ServiceHello",
        portName = "ServiceHelloPort",
        endpointInterface = "com.example.api.ServiceHello",
        targetNamespace = "http://api.example.com/"
)
public class ServiceHelloImpl implements ServiceHello {

    @Override
    public String sayHello(String name) {
        return "Bonjour, " + (name == null ? "inconnu" : name);
    }

    @Override
    public Personne findPersonById(String id) {
        return new Personne(id, "Imane Hachefi", 28); // maquette
    }
}
