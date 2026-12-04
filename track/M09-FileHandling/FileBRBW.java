
import java.io.*;

public class FileBRBW {
    public static void main(String[] args) {

        String path1 = "C:\\JuneJava\\input.txt";
        String path2 = "C:\\JuneJava\\output.txt";
        FileReader fr = null;
        FileWriter fw = null;
        BufferedReader br = null;
        BufferedWriter bw = null;

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);
            br = new BufferedReader(fr);
            bw = new BufferedWriter(fw);

            String data;
            System.out.println("BRBW Successfull........");
            while((data=br.readLine())!=null){
                bw.write(data);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        finally{

            try{
                if(br!=null)br.close();
                if(bw!=null)bw.close();
                if(fr!=null)fr.close();
                if(fw!=null)fw.close();
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }


    }

}
