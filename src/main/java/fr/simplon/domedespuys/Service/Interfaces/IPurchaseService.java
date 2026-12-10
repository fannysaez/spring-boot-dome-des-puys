package fr.simplon.domedespuys.Service.Interfaces;

import fr.simplon.domedespuys.Entity.Purchase;
import fr.simplon.domedespuys.dto.PurchasePostDTO;
import fr.simplon.domedespuys.dto.PurchasePutDTO;
import fr.simplon.domedespuys.Service.Interfaces.dao.ICreate;
import fr.simplon.domedespuys.Service.Interfaces.dao.IUpdate;
import fr.simplon.domedespuys.Service.Interfaces.dao.IGetItem;
import fr.simplon.domedespuys.Service.Interfaces.dao.ICollection;
import fr.simplon.domedespuys.Service.Interfaces.dao.IPageCollection;

public interface IPurchaseService extends
        ICreate<Purchase, PurchasePostDTO>,
        IUpdate<Purchase, PurchasePutDTO>,
        IGetItem<Purchase>,
        ICollection<Purchase>,
        IPageCollection<Purchase>
{
}