package com.guess.init;

import com.guess.model.Celebrity;
import com.guess.model.CelebrityAttribute;
import com.guess.repository.CelebrityAttributeRepository;
import com.guess.repository.CelebrityRepository;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer
        implements ApplicationListener<ContextRefreshedEvent> {

    private final CelebrityRepository celebRepo;
    private final CelebrityAttributeRepository attrRepo;
    private boolean done = false;

    public DataInitializer(CelebrityRepository celebRepo,
                           CelebrityAttributeRepository attrRepo) {
        this.celebRepo = celebRepo;
        this.attrRepo = attrRepo;
    }

    @Override
    @Transactional
    public void onApplicationEvent(ContextRefreshedEvent e) {
        if (done) return;
        done = true;
        if (celebRepo.count() > 0) {
            System.out.println("Base de données déjà initialisée avec "
                    + celebRepo.count() + " célébrités");
            return;
        }

        add("Lionel Messi", "/images/Lionel_Messi.jpg",
                "hair_color","brown","eye_color","brown",
                "nationality","argentinian","job","footballer",
                "gender","male","sport","football","married","yes",
                "award","ballon_dor","height","short",
                "skin_color","white","hair_type","straight");

        add("Cristiano Ronaldo", "/images/Cristiano_Ronaldo.jpg",
                "hair_color","black","eye_color","brown",
                "nationality","portuguese","job","footballer",
                "gender","male","sport","football","married","no",
                "award","ballon_dor","height","tall",
                "skin_color","white","hair_type","straight");

        add("Taylor Swift", "/images/Taylor_Swift.jpg",
                "hair_color","blonde","eye_color","blue",
                "nationality","american","job","singer",
                "gender","female","music_genre","pop",
                "instrument","guitar","married","no","award","grammy",
                "height","tall","skin_color","white","hair_type","straight");

        add("Beyonce", "/images/beyonce.jpg",
                "hair_color","blonde","eye_color","brown",
                "nationality","american","job","singer",
                "gender","female","music_genre","rnb",
                "married","yes","award","grammy","height","tall",
                "skin_color","black","hair_type","straight");

        add("Leonardo DiCaprio", "/images/leonardo_dicaprio.jpg",
                "hair_color","brown","eye_color","blue",
                "nationality","american","job","actor",
                "gender","male","married","no","award","oscar",
                "height","tall","skin_color","white","hair_type","straight");

        add("Shakira", "/images/shakira.jpg",
                "hair_color","blonde","eye_color","brown",
                "nationality","colombian","job","singer",
                "gender","female","music_genre","pop",
                "instrument","guitar","married","no","award","grammy",
                "height","short","skin_color","white","hair_type","wavy");

        add("Rihanna", "/images/rihanna.jpg",
                "hair_color","black","eye_color","brown",
                "nationality","barbadian","job","singer",
                "gender","female","music_genre","rnb",
                "married","no","award","grammy","height","tall",
                "skin_color","black","hair_type","straight");

        add("Jackie Chan", "/images/Jackie_Chan.jpg",
                "hair_color","black","eye_color","brown",
                "nationality","chinese","job","actor",
                "gender","male","sport","martial_arts",
                "married","yes","award","oscar","height","short",
                "skin_color","white","hair_type","straight");

        add("Elon Musk", "/images/elon_musk.jpg",
                "hair_color","brown","eye_color","blue",
                "nationality","american","job","entrepreneur",
                "gender","male","married","no","height","tall",
                "skin_color","white","hair_type","straight");

        add("Adele", "/images/Adele.jpg",
                "hair_color","brown","eye_color","blue",
                "nationality","british","job","singer",
                "gender","female","music_genre","pop",
                "instrument","piano","married","no","award","grammy",
                "height","tall","skin_color","white","hair_type","straight");

        add("Matoub Lounes", "/images/Lounes_Matoub.jpg",
                "hair_color","black","eye_color","brown",
                "nationality","algerian","job","singer",
                "gender","male","music_genre","kabyle",
                "instrument","guitar","married","yes",
                "height","tall","skin_color","white","hair_type","straight");

        add("Will Smith", "/images/smith.jpg",
                "hair_color","black","eye_color","brown",
                "nationality","american","job","actor",
                "gender","male","married","yes","award","oscar",
                "height","tall","skin_color","black","hair_type","straight");

        add("Angelina Jolie", "/images/Angelina_Jolie.jpg",
                "hair_color","brown","eye_color","blue",
                "nationality","american","job","actress",
                "gender","female","married","no","award","oscar",
                "height","tall","skin_color","white","hair_type","straight");

        add("Roger Federer", "/images/Roger_Federer.jpg",
                "hair_color","brown","eye_color","blue",
                "nationality","swiss","job","athlete",
                "gender","male","sport","tennis","married","yes",
                "height","tall","skin_color","white","hair_type","straight");

        add("Michael Jackson", "/images/Michael_Jackson.jpg",
                "hair_color","black","eye_color","brown",
                "nationality","american","job","singer",
                "gender","male","music_genre","pop",
                "married","no","award","grammy","height","tall",
                "skin_color","black","hair_type","curly");

        System.out.println(" " + celebRepo.count()
                + " celebrities loaded!");
    }

    private void add(String name, String url, String... pairs) {
        Celebrity c = new Celebrity();
        c.setName(name);
        c.setImageUrl(url);
        c = celebRepo.save(c);
        for (int i = 0; i < pairs.length; i += 2) {
            CelebrityAttribute a = new CelebrityAttribute();
            a.setCelebrity(c);
            a.setAttributeName(pairs[i]);
            a.setAttrValue(pairs[i + 1]);
            attrRepo.save(a);
        }
    }
}