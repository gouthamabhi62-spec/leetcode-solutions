class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        String [] days={"Friday", "Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday"};
        int [] daysinmonth={31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int totaldays=0;
        for(int y=1971;y<year;y++){
            totaldays+=isleapyear(y)?366:365;
        }
        for(int m=0;m<month-1;m++){
            totaldays+=daysinmonth[m];
            if(m==1 && isleapyear(year)){
                totaldays+=1;
            }
        }
        totaldays+=(day-1);
        return days[totaldays%7];
    }
    private boolean isleapyear(int year){
        return (year%4==0 && year%100!=0||year%400==0);
    }
}