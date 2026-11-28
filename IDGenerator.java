package util;

public class IDGenerator {
    private static int studentCounter = 101;
    private static int staffCounter = 201;
    private static int complaintCounter = 1001;

    public static String generateStudentId() {
        return "ST" + studentCounter++;
    }

    public static String generateStaffId() {
        return "SF" + staffCounter++;
    }

    public static String generateComplaintId() {
        return "C" + complaintCounter++;
    }
}