/**
 * 
 */
package com.alexfierro.league.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.alexfierro.league.entity.Tournament;

/**
 * @author alpha
 *
 */
@Repository
public interface TournamentRepository extends JpaRepository<Tournament, Long> {
	@Query("SELECT T FROM Tournament T WHERE ?1 BETWEEN T.startDate AND T.endDate")
	public List<Tournament> findActiveTournaments(Date date);

	@Query("SELECT T FROM Tournament T "
			+ "WHERE T.idCategoryLeague.idCategoryLeague = :categoryId "
			+ "AND T.startDate <= :endDate AND T.endDate >= :startDate")
	public List<Tournament> findOverlappingTournaments(
			@Param("categoryId") Long categoryId,
			@Param("startDate") Date startDate,
			@Param("endDate") Date endDate);
}
