package com.hibernate.service;


import com.hibernate.dto.OwnerDTO;
import com.hibernate.exception.OwnerNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public interface OwnerService {
	void saveOwner(OwnerDTO ownerDTO);

	OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;

	void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException;

	void deleteOwner(int ownerId) throws OwnerNotFoundException;

	List<OwnerDTO> findAllOwners();
}
