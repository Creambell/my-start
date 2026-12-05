// Prac_Input.js
// textFiled에 값을 입력하고 값 전달버튼을 누르면 h1태그에 값이 들어가게 하고
// 값 삭제 버튼을 누르면 h1태그에 값이 비어있게 하기
import { useState } from "react"

const Prac_Input = () =>{
    const [val, setVal] = useState()
    const [val2,setVal2] = useState()
    
    const changeval = e =>{
        console.log('val1 출력')
        setVal(e.target.value)
        
    }
    

    return(
        <div>
            <h1>{val2 ? val2 : "아무 값을 전달해주세요"}</h1>
            <input type ="text" onBlur={changeval}/>
            <br/>
            <br/>
            <button onClick={()=>{
                setVal2(val)
            }}>값 전달</button>
            <button onClick={()=>{
                setVal2('')
            }}>값 삭제</button>
        </div>
    )
}

export default Prac_Input