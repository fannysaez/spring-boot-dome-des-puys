package fr.simplon.domedespuys.Service.Interfaces.dao;

public interface IUpdate<T, D> {

    T update(String id, D dto);

}