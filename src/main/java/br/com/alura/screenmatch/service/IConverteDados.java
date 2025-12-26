package br.com.alura.screenmatch.service;

public interface IConverteDados {
    //Usamos o <T> T justamente quado não sabemos qual entidade será devolvida.
    <T> T obterDados(String jason, Class<T> classe);
}
