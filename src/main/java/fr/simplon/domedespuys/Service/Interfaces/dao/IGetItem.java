package fr.simplon.domedespuys.Service.Interfaces.dao;

public interface IGetItem<T> {

    T getById(String id);

}