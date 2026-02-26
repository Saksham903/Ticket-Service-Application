package com.gursimar.support.auth_service.Repository;

import com.gursimar.support.auth_service.model.Dto.RefreshToken;
import org.springframework.data.repository.CrudRepository;

public interface RefreshTokenRepository
        extends CrudRepository<RefreshToken, String> {
}
