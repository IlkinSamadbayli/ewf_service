//package app.english_learning_app.controller;
//
//import app.english_learning_app.model.base.GenericResponse;
//import app.english_learning_app.model.dto.UpdateWordDictionaryDto;
//import app.english_learning_app.model.dto.WordDictionaryDto;
//import app.english_learning_app.service.AppService;
//import app.english_learning_app.service.MailService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/v1/admin/")
//@RequiredArgsConstructor
//public class AdminController {
//
//    private final AppService appService;
//
//    @Autowired
//    private MailService mailService;
//    @PostMapping("add-word")
//    public ResponseEntity addWordToDictionary( @RequestBody WordDictionaryDto request){
//     GenericResponse response  =  appService.addWordToDictionary(request);
//         return new ResponseEntity(response,HttpStatus.ACCEPTED);
//    }
//
//    @PutMapping("update-word")
//    public ResponseEntity updateDictionary( @RequestBody UpdateWordDictionaryDto request){
//        GenericResponse response  =  appService.updateDictionary(request);
//        return new ResponseEntity(response,HttpStatus.ACCEPTED);
//    }
//
//    @DeleteMapping("delete-word")
//    public ResponseEntity deleteWordFromDictionary(@RequestParam("word-id") Long id){
//        return new ResponseEntity(appService.deleteWordFromDictionary(id) ,HttpStatus.ACCEPTED);
//    }
//
//
//
//
//}
