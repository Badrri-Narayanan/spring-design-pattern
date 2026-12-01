package com.school.management.repository.factory;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.school.management.repository.PeopleRepository;

/**
 * Looks up a {@link PeopleRepository} by model name. Every {@code PeopleRepository} bean registers
 * itself through {@link PeopleRepository#modelName()}, so a new entity needs no change here.
 */
@Component
public class DefaultPeopleRepositoryFactory implements PeopleRepositoryFactory {
	private final Map<String, PeopleRepository> repositories;

	public DefaultPeopleRepositoryFactory(List<PeopleRepository> repositories) {
		this.repositories = repositories.stream()
				.collect(Collectors.toUnmodifiableMap(PeopleRepository::modelName, Function.identity()));
	}

	@Override
	public PeopleRepository getRepository(String modelName) {
		return repositories.get(modelName);
	}

	@Override
	public boolean isValidModelName(String modelName) {
		return repositories.containsKey(modelName);
	}

}
