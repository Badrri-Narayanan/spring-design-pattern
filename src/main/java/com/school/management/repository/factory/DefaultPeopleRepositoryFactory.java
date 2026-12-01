package com.school.management.repository.factory;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.school.management.repository.PeopleRepository;

/**
 * Looks up a {@link PeopleRepository} by person type. Every {@code PeopleRepository} bean registers
 * itself through {@link PeopleRepository#personType()}, so a new entity needs no change here.
 */
@Component
public class DefaultPeopleRepositoryFactory implements PeopleRepositoryFactory {
	private final Map<String, PeopleRepository> repositories;

	public DefaultPeopleRepositoryFactory(List<PeopleRepository> repositories) {
		this.repositories = repositories.stream()
				.collect(Collectors.toUnmodifiableMap(PeopleRepository::personType, Function.identity()));
	}

	@Override
	public PeopleRepository getRepository(String personType) {
		return repositories.get(personType);
	}

	@Override
	public boolean supports(String personType) {
		return repositories.containsKey(personType);
	}

}
