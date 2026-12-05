// FuncStateExample.js
// 함수 컴포넌트
import { useState } from "react" // 앞에 React, 가 있어도 상관없다 초기버전형식

// const FuncStateExample = () =>{
//     const [number1, setNumber1] = useState(0) // (0) 은 기본값을 0으로 설정
//     const [number2, setNumber2] = useState(0)

//     //use는 setState라는 함수가 없기때문에 num과 그걸 수정할수있는 setNum을 만들어야한다.

//     return(
//         <div>
//             <h1>{number1}</h1>
//             <button onClick={() =>{
//                 setNumber1(number1+1)
//             }}>눌러줘</button>
//             <h1>{number2}</h1>
//             <button onClick={() =>{
//                 setNumber2(number2-1)
//             }}>눌러줘</button>

//         </div>
//     )
// }

// export default FuncStateExample

const FuncStateExample = () =>{
    const [number1, setNumber1] = useState(0) // (0) 은 기본값을 0으로 설정
    const [number2, setNumber2] = useState(0)

    //use는 setState라는 함수가 없기때문에 num과 그걸 수정할수있는 setNum을 만들어야한다.
    const numberSumOneEvnet = () =>{
        setNumber1(number1+1)
    }
    const numberSubOneEvnet = () =>{
        setNumber2(number2-1)
    }
    return(
        <div>
            <h1>{number1}</h1>
            <button onClick={() =>{
                numberSumOneEvnet();
            }}>눌러줘</button>
            <h1>{number2}</h1>
            <button onClick={() =>{
                numberSubOneEvnet();
            }}>눌러줘</button>

        </div>
    )

    
}

export default FuncStateExample