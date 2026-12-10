package fr.simplon.domedespuys.Service.Interfaces;

import fr.simplon.domedespuys.Entity.OrderProduct;
import fr.simplon.domedespuys.Service.Interfaces.dao.IPageCollection;

public interface IPurchaseProductService extends ICreatePurchaseProduct, IPageCollection<OrderProduct> {
}