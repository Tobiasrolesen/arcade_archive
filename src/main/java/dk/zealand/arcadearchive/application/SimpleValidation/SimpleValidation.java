package dk.zealand.arcadearchive.application.SimpleValidation;

import dk.zealand.arcadearchive.domain.ArcadeGame;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class SimpleValidation {

    public void validate(ArcadeGame arcadeGame) {
        int id = arcadeGame.getId();
        String title = arcadeGame.getTitle();
        int releaseYear = arcadeGame.getReleaseYear();
        String genre = arcadeGame.getGenre();
        String manufacturer = arcadeGame.getManufacturer();
        int players  = arcadeGame.getPlayers();
        boolean active = arcadeGame.isActive();
        LocalDate myObj = LocalDate.now();


        if (id < 0){
            throw new ValidationException("Id cant be less than 0");
        }

        if (title == null || title.isEmpty()){

            throw new ValidationException("Title cant be empty");
        }

        if (releaseYear <= 0 || releaseYear > myObj.getYear()){
            throw new ValidationException("ReleaseYear cant be less than 0 or greater than todays date");
        }

        if (genre == null || genre.isEmpty()){
            throw new ValidationException("Genre cant be empty");
        }

        if (manufacturer == null || manufacturer.isEmpty()){
            throw new ValidationException("Manufacturer cant be empty");
        }

        if (players <= 0){
            throw new ValidationException("Players cant be less than 0");
        }
    }
}
