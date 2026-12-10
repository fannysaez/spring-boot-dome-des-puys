package fr.simplon.domedespuys.Service.Interfaces;

import fr.simplon.domedespuys.Entity.Product;
import fr.simplon.domedespuys.Service.Interfaces.dao.ICollection;
import fr.simplon.domedespuys.Service.Interfaces.dao.ICreate;
import fr.simplon.domedespuys.Service.Interfaces.dao.IGetItem;
import fr.simplon.domedespuys.Service.Interfaces.dao.IPageCollection;
import fr.simplon.domedespuys.Service.Interfaces.dao.IUpdate;
import fr.simplon.domedespuys.dto.ProductPostDTO;
import fr.simplon.domedespuys.dto.ProductPutDTO;

public interface IProductService extends
        ICreate<Product, ProductPostDTO>,
        IUpdate<Product, ProductPutDTO>,
        IGetItem<Product>,
        ICollection<Product>,
        IPageCollection<Product>
{
}