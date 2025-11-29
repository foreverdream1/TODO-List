package com.example.restart

import android.content.Context
import androidx.compose.runtime.snapshots.SnapshotStateList
import java.io.FileNotFoundException
import java.io.ObjectInputStream
import java.io.ObjectOutputStream

const val FILE_NAME="todolist.txt"

fun writeData(items: SnapshotStateList<String>,context: Context){

    val fos=context.openFileOutput(FILE_NAME,Context.MODE_PRIVATE)//创建文件并打开，仅本应用程序可以访问这个文件
    var oas= ObjectOutputStream(fos)//对象输出流，将数据写入文件,最终的数据会写入到数据内存中
    val itemList= ArrayList<String>()//创建一个列表对象 用来打包需要保存输出的数据
    itemList.addAll(items)//将传入的数据添加到列表
    oas.writeObject(itemList)//将列表的数据写入文件
    oas.close()
}

fun readData(context: Context): SnapshotStateList<String>{

    var itemList: ArrayList<String>

    try {
        val fis=context.openFileInput(FILE_NAME)//文件输入流对象,读取数据需要这个对象
        val ois= ObjectInputStream(fis)
        itemList=ois.readObject() as ArrayList<String>
    }catch (e : FileNotFoundException){
        itemList= ArrayList()
    }



    val items= SnapshotStateList<String>()
    items.addAll(itemList)

    return items
}