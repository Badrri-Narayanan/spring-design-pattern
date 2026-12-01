package com.school.management.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class NameSearchTest {

	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = "   ")
	void missingTermMatchesEverything(String term) {
		assertThat(NameSearch.containsPattern(term)).isEqualTo("%");
	}

	@Test
	void wrapsTrimmedTermForContainsMatch() {
		assertThat(NameSearch.containsPattern("  Viola ")).isEqualTo("%Viola%");
	}

	@Test
	void escapesLikeWildcards() {
		assertThat(NameSearch.containsPattern("50%_a\\b")).isEqualTo("%50\\%\\_a\\\\b%");
	}
}
