package utilities;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.opengl.GLUtils;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static android.opengl.GLES11.GL_GENERATE_MIPMAP;
import static android.opengl.GLES20.GL_TEXTURE_2D;
import static android.opengl.GLES20.GL_TRUE;

/**
 * Created by nguyen hong phuc on 5/31/2017.
 */

public class ResHandler {

    public static Context ctx;
    public static final Map<String, TextureData> TEXTUREIDS = new HashMap<>();	//
    private static Map<String, Bitmap> BMPS = new HashMap<String, Bitmap>();	//
    private static Map<String, Typeface> TFS = new HashMap<String, Typeface>();	//

    /**
     * tra ve bitmap from assets
     * @param filename
     * @return
     */
    public static Bitmap GetBitmap(String filename) {
        Bitmap bm = BMPS.get(filename);
        if (bm == null){
            BufferedInputStream buf;
            try {
                buf = new BufferedInputStream(ctx.getAssets().open(filename));
                bm = BitmapFactory.decodeStream(buf);
                BMPS.put(filename, bm);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return bm;
    }

    public static Typeface GetTypeface(Context ctx, String filename){
        Typeface tf = TFS.get(filename);
        if (tf == null){
            tf = Typeface.createFromAsset(ctx.getAssets(), filename);
            TFS.put(filename, tf);
        }
        return tf;
    }

    public String nextBitmap(String path, String name) {
        try {
            String[] arr = ctx.getAssets().list(path);
            for(int i=0;i<arr.length;i++){
                if (arr[i].equals(name)){
                    i++;
                    if (i>=arr.length)
                        i=0;
                    return arr[i];
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
	
	public static Map<Integer,int[]> GetMapIntArrayInt(Context ctx, String filename){
        Map<Integer,int[]> maps = new HashMap<Integer, int[]>();
        DataInputStream dis;
        try {
            dis = new DataInputStream( ctx.getAssets().open(filename));
            String line;
            while((line = dis.readLine()) != null){
                String[] arr = line.split(" ");
                int[] frames = new int[arr.length-1];
                for(int i=1;i<arr.length;i++){
                    frames[i-1] = Integer.parseInt(arr[i]);
                }
                maps.put(Integer.parseInt(arr[0]), frames);
            }
            return maps;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void Texture(Context ctx, String name, int textureID) {
        int id = ctx.getResources().getIdentifier("drawable/"+name, null, ctx.getPackageName());// Retrieve our image from resources.
        Bitmap bmp = BitmapFactory.decodeResource(ctx.getResources(), id);// Temporary create a bitmap
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);        // Bind texture to texturename
        GLES20.glBindTexture(GL_TEXTURE_2D, textureID);
        GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);        // Set filtering
        GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GL_TEXTURE_2D, GL_GENERATE_MIPMAP, GL_TRUE);
        GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_REPEAT);
        GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_REPEAT);
        GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
        GLUtils.texImage2D(GL_TEXTURE_2D, 0, bmp, 0);// Load the bitmap into the bound texture.
        bmp.recycle();// We are done using the bitmap so we should recycle it.
    }

    public static TextureData TextureAsset(Context ctx, String filename, int textureId) {
        TextureData texData = new TextureData(textureId,0,0);
        BufferedInputStream buf;
        try {
            buf = new BufferedInputStream(ctx.getAssets().open(filename));
            Bitmap bmp = BitmapFactory.decodeStream(buf);
            texData.w = bmp.getWidth();
            texData.h = bmp.getHeight();
            GLES20.glActiveTexture(GLES20.GL_TEXTURE0);        // Bind texture to texturename
            GLES20.glBindTexture(GL_TEXTURE_2D, textureId);
            GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);        // Set filtering
            GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameteri(GL_TEXTURE_2D, GL_GENERATE_MIPMAP, GL_TRUE);
            GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_REPEAT);
            GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_REPEAT);
            GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
            GLUtils.texImage2D(GL_TEXTURE_2D, 0, bmp, 0);// Load the bitmap into the bound texture.
            bmp.recycle();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return texData;
    }

    public static void TextureAsset(Context ctx){
        int texturId = 1;
        try {
            String[] list = ctx.getAssets().list("");
            for (String str : list) {
                if (str.endsWith(".png") || str.endsWith(".jpg")) {
                    String filepath = str;
                    TextureData texData = TextureAsset(ctx, filepath,texturId);
                    TEXTUREIDS.put(filepath, texData);
                    texturId++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static TextureData getBitmap(String filepath){
        return TEXTUREIDS.get(filepath);
    }



    /*public int getBitmap(String filename) {
        Log.v("MyDebug","filename = "+filename);
        Integer textureId;
        if ((textureId = TEXTUREIDS.get(filename))!=null){

        }else{
            BufferedInputStream buf;
            try {
                buf = new BufferedInputStream(ctx.getAssets().open(filename));
                Bitmap bmp = BitmapFactory.decodeStream(buf);
                GLES20.glActiveTexture(GLES20.GL_TEXTURE0);        // Bind texture to texturename
                GLES20.glBindTexture(GL_TEXTURE_2D, TEXTUREID);
                GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);        // Set filtering
                GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
                GLES20.glTexParameteri(GL_TEXTURE_2D, GL_GENERATE_MIPMAP, GL_TRUE);
                GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_REPEAT);
                GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_REPEAT);
                GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
                GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
                GLUtils.texImage2D(GL_TEXTURE_2D, 0, bmp, 0);// Load the bitmap into the bound texture.
                bmp.recycle();
                textureId = TEXTUREID;
                TEXTUREIDS.put(filename,TEXTUREID);
                TEXTUREID++;
                return TEXTUREID;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return textureId;
    }*/
}
