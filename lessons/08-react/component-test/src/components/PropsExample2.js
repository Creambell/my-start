import {Component} from 'react'

class propsEx2 extends Component{
    render(){
        const {food,children} = this.props;
        return(
            <div>
                <div>오늘 먹고 싶은 음식은 {food} 입니다.</div>
                <div>내일 먹고 싶은 음식은 {children} 입니다.</div>
            </div>

        );
    }

}

propsEx2.defaultProps = {food:'삼겹살'}


export default propsEx2;