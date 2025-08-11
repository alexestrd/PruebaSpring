package com.mifel.PruebaMifel.service;

public interface CifradoService {
    String cifrar(String datos) throws Exception;

    String descifrar(String datosCifradosBase64) throws Exception;
}
