package app.english_learning_app.service;

import app.english_learning_app.dao.entity.WordsDictionaryEntity;
import app.english_learning_app.exception.DatabaseException;
import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.UpdateWordDictionaryDto;
import app.english_learning_app.model.dto.WordDictionaryDto;
import app.english_learning_app.repository.IrregularVerbRepository;
import app.english_learning_app.repository.WordDictionaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.zip.DataFormatException;

@Service
public class AppService {

    private WordDictionaryRepository wordDictionaryRepository;
    private IrregularVerbRepository irregularVerbRepository;

    @Autowired
    public void setIrregularVerbRepository(IrregularVerbRepository irregularVerbRepository) {
        this.irregularVerbRepository = irregularVerbRepository;
    }

    @Autowired
    public void setWordDictionaryRepository(WordDictionaryRepository wordDictionaryRepository) {
        this.wordDictionaryRepository = wordDictionaryRepository;
    }


    public GenericResponse addWordToDictionary(WordDictionaryDto addWordRequest) {
        try {
            wordDictionaryRepository.save(WordsDictionaryEntity.builder().word(addWordRequest.getWordEng()).wordTranslationAz(addWordRequest.getWordAze()).build());
        } catch (Exception e) {
            return new GenericResponse(false, "Error", e.getMessage());
        }
        return new GenericResponse(true, "OK", "Successfully added");
    }


    public GenericResponse updateDictionary(UpdateWordDictionaryDto request) {
        try {
           WordsDictionaryEntity entity=  wordDictionaryRepository.findById(request.getId()).orElseThrow(()-> new DatabaseException(HttpStatus.NOT_FOUND.name() ,"Update edilecek data bazada movcud deyil"));
            entity.setWord(request.getWordEng());
            entity.setWordTranslationAz(request.getWordAze());
            wordDictionaryRepository.save(entity);
        } catch (Exception e) {
            return new GenericResponse(false, "Error", e.getMessage());
        }
        return new GenericResponse(true, "OK", "Successfully updated");
    }

    public GenericResponse deleteWordFromDictionary(Long wordId) {
        try {
            WordsDictionaryEntity entity=  wordDictionaryRepository.findById(wordId).orElseThrow(()-> new DatabaseException(HttpStatus.NOT_FOUND.name() ,"Silenecek data bazada movcud deyil"));

            wordDictionaryRepository.delete(entity);
        } catch (Exception e) {
            return new GenericResponse(false, "Error", e.getMessage());
        }
        return new GenericResponse(true, "OK", "Successfully deleted");
    }
}
