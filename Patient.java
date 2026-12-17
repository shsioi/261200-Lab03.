//680610797 Sutinnawat Jantaraworachet
public class Patient {
    private int id;        // patient's ID
    private String name;// patient's full name
    private String bloodGroup; // BLOODGROUP OF PATEINT
    private String phoneNumber;//phoneNumber
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms


    public Patient () {
        this(999,"Unknow",0,0.0,0.0,"Unknow","Unknow PhoneNumber");//default data
        //no use but ez to check order

    }

    public Patient(int id, String name, int birthYear, double height, double weight , String bloodGroup ,String phoneNumber) {

        if(id>0){
            this.id = id;
        }else {
            this.id = -id; // assume that user may add wrong อักษร
        }

        this.name = name;

        String normalizedBlood = bloodGroup == null ? "Unknow" : bloodGroup.trim().toUpperCase();//ถ้าไม่มีค่าส่งมา (null) default เป็น Unknow ลบ( )เปลี่ยนเป็นตัวใหญ่
        if ("A".equals(normalizedBlood) //normalizedBloodเป็น a A มั้ย
                || "B".equals(normalizedBlood)//normalizedBloodเป็น b B มั้ย
                || "AB".equals(normalizedBlood)// normalizedBloodเป็น ab AB มั้ย
                || "O".equals(normalizedBlood)) //normalizedBloodเป็น o O มั้ย
            {
            this.bloodGroup = normalizedBlood; //bloodGroup = ตัวแปรใหม่
        } else {
            this.bloodGroup = "Unknown";// default อีกรอบถ้าไม่ใช่ 8 ตัวข้างบน
        }//ถามเอไอมา

        this.phoneNumber = phoneNumber;

        if(birthYear >= 1900 && birthYear <= 2026) {
            this.birthYear = birthYear;
        }else {
            this.birthYear = 2000;//assume that default is 2000 and btwe 1900 to 2026
        }

        if(height >= 30 && height <= 300.0){
            this.height = height;
        }else {
            this.height = 165.00;  //assume that default H is 165 and 30 -300 cm for poeple
        }

        if(weight >= 0.5 && weight<= 500.0) { //assume that weight btwe 0.5 to 500 kg
            this.weight = weight;
        }else {
            this.weight = 50.00; //assume that weight 50 is default
        }
        //ตัวเลขควรใส่ตัวแปรเพื่อการแก้ไข
        // TODO: Initialize fields with validation
        // Consider: What makes a valid birthYear? What are valid ranges for height and weight?
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear(){
        return this.birthYear;
    }

    public double getHeight(){
        return this.height;
    }
    public double getWeight(){
        return this.weight;
    }

    public double getBMI(){
        double bmi;
        bmi = (weight  / ((height/100.0 )*(height/100.0 )));//aready kilogram
        return bmi;
    };

    public int getAge(int currentYear) {
        // TODO: Validate that currentYear is NOT less than publicationYear.จารแก้ เป็นมากกว่า 0
        // If valid, calculate and return the age.
        // If invalid, return -1 (do not use System.out.println).
        //จารแก้เป็นถ้า มากกว่า 2000 return currentYear - this.birthYear;
        if (currentYear < 0) {     // assume year cant not b negative

            return -1;  //-1 mean mark as high attention

        }
        else if(currentYear < this.birthYear) {  //   current year cant not be less than birthYear unless u have timemachine

            return -1; //-1 mean mark as high attention

        }

    return currentYear - this.birthYear;

    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + " year\n" +
                "Patient Height (cm): " + height + " cm\n" +
                "Patient Weight (kg): " + weight + " kg\n" +
                "Patient Blood Group : " + bloodGroup + "\n"+
                "Patient Phone Number : " + phoneNumber + "\n";

    }
}