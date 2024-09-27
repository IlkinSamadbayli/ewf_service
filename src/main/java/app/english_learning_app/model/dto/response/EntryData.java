package app.english_learning_app.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EntryData {

    private int index;
    private String inputData;
    private  String completedOn;
    private String emailAddress;
    private String asciiEmailAddressDomainPart;
    private String emailAddressLocalPart;
    private String emailAddressDomainPart;
    private Boolean hasInternationalDomainName;
    private Boolean hasInternationalMailboxName;
    private Boolean isDisposableEmailAddress;
    private Boolean isRoleAccount;
    private Boolean isFreeEmailAddress;
    private String status;
    private String classification;



}
