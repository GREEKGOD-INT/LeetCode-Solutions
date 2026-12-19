class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        
        int h1,m1,s1;
        h1=((startTime.charAt(0)-'0')*10) + (startTime.charAt(1)-'0');
        m1=((startTime.charAt(3)-'0')*10) + (startTime.charAt(4)-'0');
        s1=((startTime.charAt(6)-'0')*10) + (startTime.charAt(7)-'0');
        int start = h1*3600 + m1*60 + s1;

        int h2,m2,s2;
        h2=((endTime.charAt(0)-'0')*10) + (endTime.charAt(1)-'0');
        m2=((endTime.charAt(3)-'0')*10) + (endTime.charAt(4)-'0');
        s2=((endTime.charAt(6)-'0')*10) + (endTime.charAt(7)-'0');
        int end = h2*3600 + m2*60 + s2;

        return (end - start);
    }
}