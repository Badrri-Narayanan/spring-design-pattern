package com.school.management.repositories;

/** Builds the SQL {@code LIKE} argument for a name search. */
final class NameSearch {

	private NameSearch() {
	}

	/**
	 * Returns a "contains" pattern for {@code searchTerm}, with LIKE wildcards escaped so they
	 * match literally. A null or blank term matches every row.
	 */
	static String containsPattern(String searchTerm) {
		if (searchTerm == null || searchTerm.isBlank()) {
			return "%";
		}
		String escaped = searchTerm.strip()
				.replace("\\", "\\\\")
				.replace("%", "\\%")
				.replace("_", "\\_");
		return "%" + escaped + "%";
	}
}
