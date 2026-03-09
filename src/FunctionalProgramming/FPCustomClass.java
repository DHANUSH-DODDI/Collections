package FunctionalProgramming;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Course{
    private String name;
    private String category;
    private int reviewScore;
    private int noOfStudents;

    public Course(String name, String category, int reviewScore, int noOfStudents) {
        super();
        this.name = name;
        this.category = category;
        this.reviewScore = reviewScore;
        this.noOfStudents = noOfStudents;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {

    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public int getReviewScore() {
        return reviewScore;
    }
    public void setReviewScore(int reviewScore) {
        this.reviewScore = reviewScore;
    }
    public int getNoOfStudents() {
        return noOfStudents;
    }
    public void setNoOfStudents(int noOfStudents) {
        this.noOfStudents = noOfStudents;
    }

    public String toString(){
        return name + " : " +  category + " : " + reviewScore + " : " + noOfStudents;
    }


}


public class FPCustomClass {
    public static void main(String[] args) {
        List<Course> courses = List.of(
                new Course("Spring", "Framework", 98, 34322),
                new Course("Spring Boot", "Framework", 95, 21000),
                new Course("API", "Microservices", 92, 22000),
                new Course("Microservices", "Microservices", 96, 18000),
                new Course("AWS", "Cloud", 91, 25000),
                new Course("Azure", "Cloud", 89, 22000),
                new Course("Docker", "DevOps", 93, 27000),
                new Course("Kubernetes", "DevOps", 94, 20000)
        );

     //allMatch

     //System.out.println(courses.stream().allMatch(course -> course.getReviewScore() >= 100));
        //noneMatch
        //System.out.println(courses.stream().noneMatch(course -> course.getReviewScore() <= 100));
//anyMatch
        //System.out.println(courses.stream().anyMatch(course -> course.getReviewScore() >= 90));

       // Comparator<Course> comparator = Comparator.comparing(Course::getReviewScore);

        Comparator<Course> checkWithMultipleConditions = Comparator.comparing(Course::getReviewScore).thenComparingInt(Course::getNoOfStudents);


        //System.out.println(courses.stream().sorted(checkWithMultipleConditions.reversed()).collect(Collectors.toList()));

//        System.out.println(courses.stream()
//                .sorted(checkWithMultipleConditions.reversed())
//                        .limit(3)
//                .collect(Collectors.toList()));

        /*System.out.println(courses.stream()
                .sorted(checkWithMultipleConditions.reversed())
                .skip(3)
                        .limit(2)
                .collect(Collectors.toList())); */
        //takeWhile
        /*courses.stream()
                .takeWhile(course -> course.getReviewScore() > 90)
                .forEach(System.out::println);*/
        //max
        /*System.out.println(courses.stream()
                .max(checkWithMultipleConditions));*/

        /*System.out.println(
                courses.stream()

                .filter(course -> course.getReviewScore() > 90)
                        .findAny()

        );*/
        //avg ,sum
        /*System.out.println(
                courses.stream()
                        .filter(course -> course.getReviewScore() > 90)
                        .mapToInt(Course::getNoOfStudents)
                        .average()


        ); */

        System.out.println(courses.stream()
                .collect(Collectors.groupingBy(Course::getCategory , Collectors.counting())));
    }
}
