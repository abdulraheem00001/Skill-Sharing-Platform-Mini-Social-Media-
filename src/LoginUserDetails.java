import java.util.ArrayList;
import java.util.Arrays;

public class LoginUserDetails {

    static String fullName;
    static String userName;
    static String email;
    static String age;
    static String gender;
    static String location;
    static ArrayList<String> skills = new ArrayList<String>();
    static String shortBio;
    static String communicationMethod;
    static String language;
    static String phoneNumber;

    public static void setUserDetails(String FullName, String PhoneNumber, String UserName, String Email, String Age, String Gender, String Location, String Skills, String ShortBio, String CommunicationMethod, String Language) {
        fullName = FullName;
        phoneNumber = PhoneNumber;
        userName = UserName;
        email = Email;
        age = Age;
        gender = Gender;
        location = Location;

        skills = Utility.makeArrayListOfString(Skills);

        shortBio = ShortBio;
        communicationMethod = CommunicationMethod;
        language = Language;
    }
}
