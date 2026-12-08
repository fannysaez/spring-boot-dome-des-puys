package fr.simplon.domedespuys.Service.Interfaces.dao;

public interface ICreate<T, D> {

    T create(D dto);

}