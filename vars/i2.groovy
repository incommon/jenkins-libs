class i2 implements Serializable {

  def maintainer() {
    "tier"
  }

  def caution(message){
    echo "Hello, ${maintainer}! CAUTION: ${message}"
  }
}