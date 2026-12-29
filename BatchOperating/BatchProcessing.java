 class StudentJob{
    String name;
    int marks;

    public StudentJob(String name,int marks) {
        this.name=name;
        this.marks=marks;
    }
    public void excute(){
        System.out.println("Processing...."+name);

        double percentage=marks;
        System.out.println("Marks:"+marks);
        System.out.println("Percentage"+percentage+"%");
        System.out.println("-------------------------------");
    }
    
}
public class BatchProcessing{
    public static void main(String[] args) {
        StudentJob[]batch={
            new StudentJob("Akhila", 75),
            new StudentJob("Akshiii", 85),
            new StudentJob("Sahasra", 50)
        };
        for(StudentJob job:batch){
            job.excute();
        }
    }
}
/*
Batch Os: Taks are submitted at once all ...
and Processing of each task is done one by one called Batches wise.

What did you practically understand?
1. We collected multiple jobs.
2. We stored them in a batch.
3. The system processed them automatically.
4. The user didn't need to interact with every job.
5. The next job was processed after the previous one.
This demonstrates the fundamental idea of batch processing.

*/