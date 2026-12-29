/**
 * 
 */
package com.alexfierro.league.service;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alexfierro.league.controller.LeagueException;
import com.alexfierro.league.entity.Tournament;
import com.alexfierro.league.repository.TournamentRepository;

/**
 * @author alpha
 *
 */
@Service
public class TournamentService {
	@Autowired
	private TournamentRepository tournamentRep;

	public List<Tournament> listTournaments() {
		return tournamentRep.findAll();
	}

	public Tournament saveTournament(Tournament tournament) throws LeagueException {
		Long categoryId = tournament.getIdCategoryLeague().getIdCategoryLeague();
		List<Tournament> overlappingTournaments = tournamentRep.findOverlappingTournaments(
				categoryId,
				tournament.getStartDate(),
				tournament.getEndDate());

		boolean hasOverlap = overlappingTournaments.stream()
				.anyMatch(existingTournament -> !existingTournament.getIdTournament()
						.equals(tournament.getIdTournament()));

		if (hasOverlap) {
			throw new LeagueException(
					"The category league already has a tournament for the selected period.");
		}

		return tournamentRep.save(tournament);
	}

	public Optional<Tournament> findTournamentById(Long tournamentId) {
		return tournamentRep.findById(tournamentId);
	}

	public void deleteTournament(Long tournamentId) {
		tournamentRep.deleteById(tournamentId);
	}

	public List<Tournament> findActiveTournaments(Date date) {
		return tournamentRep.findActiveTournaments(date);
	}
}
