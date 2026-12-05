// Prac_NumInDecrease.js
// 한 숫자를 가지고 버튼 두개로 1씩 올리고 내리는 클래스 컴포넌트 만들기
// 화면 : - 숫자 +

import { Component } from "react";

class Prac_NumInDecrease extends Component{

    constructor(props){
        super(props)
        this.state = {num1:0};
    }
    render(){
        const {num1} = this.state;

        return(
            <div>
                <button onClick={() =>{
                    this.setState({num1:num1+1});
                }}>버튼1</button>
                <h1>{num1}</h1>
                <button onClick={() =>{
                    this.setState({num1:num1-1})
                }}>버튼2</button>
            </div>

        );
    }
}

export default Prac_NumInDecrease;