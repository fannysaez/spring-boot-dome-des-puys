package fr.simplon.domedespuys.Service.Interfaces;

import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.dto.UserPutDTO;
import fr.simplon.domedespuys.Entity.User;
import fr.simplon.domedespuys.Service.Interfaces.dao.ICreate;
import fr.simplon.domedespuys.Service.Interfaces.dao.IDelete;
import fr.simplon.domedespuys.Service.Interfaces.dao.IGetItem;
import fr.simplon.domedespuys.Service.Interfaces.dao.IPageCollection;
import fr.simplon.domedespuys.Service.Interfaces.dao.IUpdate;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface IUserService extends
        ICreate<User, UserPostDTO>,
        IUpdate<User, UserPutDTO>,
        IDelete,
        IGetItem<User>,
        IPageCollection<User>,
        UserDetailsService
{
}