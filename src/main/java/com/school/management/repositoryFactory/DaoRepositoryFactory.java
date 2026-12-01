package com.school.management.repositoryFactory;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.school.management.repositories.DaoRepository;

/**
 * Looks up a {@link DaoRepository} by model name. Every {@code DaoRepository} bean registers
 * itself through {@link DaoRepository#modelName()}, so a new entity needs no change here.
 */
@Service
public class DaoRepositoryFactory implements AbstractDaoRepositoryFactory {
	private final Map<String, DaoRepository> repositories;

	public DaoRepositoryFactory(List<DaoRepository> repositories) {
		this.repositories = repositories.stream()
				.collect(Collectors.toUnmodifiableMap(DaoRepository::modelName, Function.identity()));
	}

	@Override
	public DaoRepository getRepository(String modelName) {
		return repositories.get(modelName);
	}

	@Override
	public boolean isValidModelName(String modelName) {
		return repositories.containsKey(modelName);
	}

}
