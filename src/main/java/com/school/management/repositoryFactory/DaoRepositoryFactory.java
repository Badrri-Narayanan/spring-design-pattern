package com.school.management.repositoryFactory;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.school.management.repository.PeopleRepository;

/**
 * Looks up a {@link PeopleRepository} by model name. Every {@code PeopleRepository} bean registers
 * itself through {@link PeopleRepository#modelName()}, so a new entity needs no change here.
 */
@Service
public class DaoRepositoryFactory implements AbstractDaoRepositoryFactory {
	private final Map<String, PeopleRepository> repositories;

	public DaoRepositoryFactory(List<PeopleRepository> repositories) {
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
