package com.hibernate.repository.impl;

import com.hibernate.entity.Owner;
import com.hibernate.entity.Pet;
import com.hibernate.repository.OwnerRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import org.hibernate.Hibernate;
import org.springframework.orm.jpa.EntityManagerFactoryAccessor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class OwnerRepositoryImpl implements OwnerRepository {
	@PersistenceUnit
	private EntityManagerFactory entityManagerFactory;
	public void save(Owner owner) {
		try(EntityManager em=entityManagerFactory.createEntityManager()){
			em.getTransaction().begin();
			em.persist(owner);
			em.getTransaction().commit();
		}
	}

	@Override
	public Optional<Owner> findById(int ownerId) {
		try(EntityManager em =entityManagerFactory.createEntityManager() ) {
			Owner owner=em.find(Owner.class,ownerId);

//			System.out.println(owner.getPet().getClass().getName());
//			Hibernate.initialize(owner.getPet());
//			System.out.println(owner.getPet().getClass().getName());
			if(Objects.nonNull(owner)) {

				Pet pet = Hibernate.unproxy(owner.getPet(), Pet.class);
				System.out.println(pet.getClass().getName());

				owner.setPet(pet);
			}
			return Optional.of(owner);

		}
	}

	@Override
	public void updatePetDetails(int ownerId, String petName) {
		try (EntityManager em=entityManagerFactory.createEntityManager()){
			em.getTransaction().begin();
			Owner owner=em.find(Owner.class,ownerId);
			owner.getPet().setName(petName);
			em.getTransaction().commit();
		}
	}

	@Override
	public void deleteById(int ownerId) {
		try (EntityManager em=entityManagerFactory.createEntityManager()){
			em.getTransaction().begin();
			Owner owner=em.find(Owner.class,ownerId);
			em.remove(owner);
			em.getTransaction().commit();
		}
	}

	@Override
	public List<Owner> findAll() {
		String jpql="SELECT o FROM Owner o JOIN FETCH o.pet";
		try (EntityManager entityManager=entityManagerFactory.createEntityManager()){
			return entityManager.createQuery(jpql,Owner.class).getResultList();
		}
	}
}