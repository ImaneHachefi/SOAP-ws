package com.example.client;

import javax.xml.namespace.QName;

import com.example.api.ServiceHello;
import jakarta.xml.ws.Service;
import java.net.URL;

public class UserDemo {
    public static void main(String[] args) throws Exception {
        URL wsdl = new URL("http://localhost:8080/services/hello?wsdl");
        QName qname = new QName("http://api.example.com/", "ServiceHello");
        Service svc = Service.create(wsdl, qname);
        ServiceHello port = svc.getPort(ServiceHello.class);

        System.out.println(port.sayHello("JavaUser"));
        System.out.println(port.findPersonById("P-777").getName());
    }
}