// ClassStateExample.js
import { Component } from "react";

class ClassStateExample extends Component{
    /*
        component 생명 주기 함수
            render(), constructor(), getDerivedStateFromProps(),componentDidMount()
            render()    
            : 화면에 코드를 그려주는 함수
            constructor(props)
            : 처음 한번만 호출
                컴포넌트 안에서 사용되는 state변수를 선언하고
                부모 객체에서 받은 props를 초기화할 떄 사용
    */


    constructor(props){
        super(props)
        this.state = {num1:0,num2:0};
    }


    render(){
        const {num1,num2} = this.state;
        const {btnName} = this.props;
        return (
        <div>
            <h1>{num1}</h1>
            <button onClick={()=>{
                this.numberSumOneEvnet(); /*또는 {btnName}으로도 가능*/
                }}>Click Me!</button>
            <h1>{num2}</h1>
            <button onClick={this.numberSubOneEvent}>Click Me!</button>
            



        </div>);
    }


    numberSumOneEvnet = () =>{
        this.setState({num1:this.state.num1+1});
    }
    numberSubOneEvent = () =>{
        this.setState({num2:this.state.num2-1});
    }

}

export default ClassStateExample;