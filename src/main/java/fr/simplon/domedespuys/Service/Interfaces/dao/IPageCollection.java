package fr.simplon.domedespuys.Service.Interfaces.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IPageCollection<T> {

    Page<T> getPage(Pageable pageable);

}