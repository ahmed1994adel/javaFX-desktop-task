package com.service;

import com.model.Client;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public interface ClientService {

    public Client save (Client client);
    public List<Client> list ();

}
