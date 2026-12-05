// Prac_NumInDecrease2.js
// 한 숫자를 가지고 버튼 두개로 1씩 올리고 내리는 함수 컴포넌트 만들기
// 화면 : - 숫자 +
import { useState } from "react";

const Prac_NumInDecrease2 = () =>{
    
    const [number,setNumber] = useState(0)

        return(
            <div>
                <button onClick={() =>{
                    setNumber({number:number+1});
                }}>버튼1</button>
                <h1>{number}</h1>
                <button onClick={() =>{
                    setNumber({number:number-1})
                }}>버튼2</button>

            </div>
        )
}

export default Prac_NumInDecrease2
