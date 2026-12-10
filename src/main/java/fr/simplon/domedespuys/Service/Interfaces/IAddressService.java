package fr.simplon.domedespuys.Service.Interfaces;

import fr.simplon.domedespuys.Entity.Address;
import fr.simplon.domedespuys.Service.Interfaces.dao.ICreate;
import fr.simplon.domedespuys.Service.Interfaces.dao.IDelete;
import fr.simplon.domedespuys.Service.Interfaces.dao.IGetItem;
import fr.simplon.domedespuys.Service.Interfaces.dao.IPageCollection;
import fr.simplon.domedespuys.Service.Interfaces.dao.IUpdate;
import fr.simplon.domedespuys.dto.AddressDTO;

public interface IAddressService extends
        ICreate<Address, AddressDTO>,
        IUpdate<Address, AddressDTO>,
        IGetItem<Address>,
        IDelete,
        IPageCollection<Address>
{
}